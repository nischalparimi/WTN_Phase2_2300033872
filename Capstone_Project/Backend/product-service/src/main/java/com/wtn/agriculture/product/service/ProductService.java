package com.wtn.agriculture.product.service;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.Clock;
import java.time.Instant;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import com.wtn.agriculture.product.api.ProductRequest;
import com.wtn.agriculture.product.api.ProductResponse;
import com.wtn.agriculture.product.model.Product;
import com.wtn.agriculture.product.model.ProductCategory;
import com.wtn.agriculture.product.repository.ProductCategoryRepository;
import com.wtn.agriculture.product.repository.ProductRepository;

@Service
public class ProductService {
    private static final Set<String> IMAGE_TYPES=Set.of("image/jpeg","image/png","image/webp");
    private static final Set<String> SORT_FIELDS=Set.of("name","price","createdAt");
    private final ProductRepository products; private final ProductCategoryRepository categories; private final Clock clock; private final long maxImageBytes;
    public ProductService(ProductRepository products,ProductCategoryRepository categories,Clock clock,@Value("${product.image.max-bytes:5242880}") long maxImageBytes){this.products=products;this.categories=categories;this.clock=clock;this.maxImageBytes=maxImageBytes;}

    @Transactional
    public ProductResponse create(Long authenticatedUserId,boolean admin,ProductRequest request){
        Long farmerId=admin?request.farmerId():authenticatedUserId;
        if(farmerId==null)throw new ImageValidationException("Admin must supply farmerId when creating a product.");
        ProductCategory category=categories.findById(request.categoryId()).orElseThrow(CategoryNotFoundException::new);
        return ProductResponse.from(products.saveAndFlush(new Product(farmerId,category,request.name(),request.description(),request.price(),request.unit(),request.sku(),Instant.now(clock))));
    }
    @Transactional(readOnly=true) public ProductResponse get(Long id){return ProductResponse.from(find(id));}
    @Transactional(readOnly=true)
    public Page<ProductResponse> search(String query,Long categoryId,Long farmerId,BigDecimal minPrice,BigDecimal maxPrice,int page,int size,String sortBy,String direction){
        if(page<0||size<1||size>100)throw new ImageValidationException("page must be non-negative and size must be between 1 and 100.");
        if(minPrice!=null&&maxPrice!=null&&minPrice.compareTo(maxPrice)>0)throw new ImageValidationException("minPrice must not exceed maxPrice.");
        if(!SORT_FIELDS.contains(sortBy))throw new ImageValidationException("sortBy must be one of name, price, or createdAt.");
        Sort.Direction sortDirection;try{sortDirection=Sort.Direction.fromString(direction);}catch(IllegalArgumentException e){throw new ImageValidationException("direction must be asc or desc.");}
        Specification<Product> spec=(root,q,cb)->cb.conjunction();
        if(query!=null&&!query.isBlank()){String like="%"+query.trim().toLowerCase(Locale.ROOT)+"%";spec=spec.and((root,q,cb)->cb.or(cb.like(cb.lower(root.get("name")),like),cb.like(cb.lower(root.get("description")),like),cb.like(cb.lower(root.get("sku")),like)));}
        if(categoryId!=null)spec=spec.and((root,q,cb)->cb.equal(root.get("category").get("id"),categoryId));
        if(farmerId!=null)spec=spec.and((root,q,cb)->cb.equal(root.get("farmerId"),farmerId));
        if(minPrice!=null)spec=spec.and((root,q,cb)->cb.greaterThanOrEqualTo(root.get("price"),minPrice));
        if(maxPrice!=null)spec=spec.and((root,q,cb)->cb.lessThanOrEqualTo(root.get("price"),maxPrice));
        Pageable pageable=PageRequest.of(page,size,Sort.by(sortDirection,sortBy));
        return products.findAll(spec,pageable).map(ProductResponse::from);
    }
    @Transactional public ProductResponse update(Long id,Long authenticatedUserId,boolean admin,ProductRequest request){Product p=find(id);requireOwnerOrAdmin(p,authenticatedUserId,admin);if(request.farmerId()!=null&&!admin&&!request.farmerId().equals(p.getFarmerId()))throw new ImageValidationException("A farmer cannot transfer product ownership.");Long farmerId=admin&&request.farmerId()!=null?request.farmerId():p.getFarmerId();if(!farmerId.equals(p.getFarmerId()))throw new ImageValidationException("Product ownership transfer is not supported.");ProductCategory c=categories.findById(request.categoryId()).orElseThrow(CategoryNotFoundException::new);p.update(c,request.name(),request.description(),request.price(),request.unit(),request.sku(),Instant.now(clock));return ProductResponse.from(p);}
    @Transactional public void delete(Long id,Long userId,boolean admin){Product p=find(id);requireOwnerOrAdmin(p,userId,admin);products.delete(p);}
    @Transactional public ProductResponse uploadImage(Long id,Long userId,boolean admin,MultipartFile file){Product p=find(id);requireOwnerOrAdmin(p,userId,admin);if(file==null||file.isEmpty())throw new ImageValidationException("A non-empty JPEG, PNG, or WebP image is required.");if(file.getSize()>maxImageBytes)throw new ImageValidationException("Image exceeds the configured size limit.");String type=file.getContentType()==null?"":file.getContentType().toLowerCase(Locale.ROOT);if(!IMAGE_TYPES.contains(type))throw new ImageValidationException("Only JPEG, PNG, and WebP images are supported.");try{byte[] bytes=file.getBytes();if(!matchesSignature(type,bytes))throw new ImageValidationException("Image bytes do not match the declared image type.");p.setImage(type,bytes,Instant.now(clock));return ProductResponse.from(p);}catch(IOException e){throw new ImageValidationException("Image could not be read.");}}
    @Transactional(readOnly=true) public ImageContent image(Long id){Product p=find(id);byte[] data=p.getImageData();if(data==null)throw new ProductNotFoundException();return new ImageContent(p.getImageMediaType(),data);}
    private Product find(Long id){return products.findById(id).orElseThrow(ProductNotFoundException::new);}
    private static void requireOwnerOrAdmin(Product p,Long userId,boolean admin){if(!admin&&!p.getFarmerId().equals(userId))throw new org.springframework.security.access.AccessDeniedException("Only the owning farmer or an Admin may modify this product.");}
    private static boolean matchesSignature(String type,byte[] b){if(type.equals("image/png"))return b.length>=8&&(b[0]&255)==0x89&&b[1]==0x50&&b[2]==0x4e&&b[3]==0x47&&b[4]==0x0d&&b[5]==0x0a&&b[6]==0x1a&&b[7]==0x0a;if(type.equals("image/jpeg"))return b.length>=3&&(b[0]&255)==0xff&&(b[1]&255)==0xd8&&(b[2]&255)==0xff;return b.length>=12&&b[0]==0x52&&b[1]==0x49&&b[2]==0x46&&b[3]==0x46&&b[8]==0x57&&b[9]==0x45&&b[10]==0x42&&b[11]==0x50;}
    public record ImageContent(String mediaType,byte[] bytes){public ImageContent{bytes=bytes.clone();}@Override public byte[] bytes(){return bytes.clone();}}
}
