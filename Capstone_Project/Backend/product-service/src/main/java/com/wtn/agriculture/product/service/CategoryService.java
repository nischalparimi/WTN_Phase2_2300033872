package com.wtn.agriculture.product.service;
import java.time.Clock;
import java.time.Instant;
import java.util.List;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.wtn.agriculture.product.api.CategoryRequest;
import com.wtn.agriculture.product.api.CategoryResponse;
import com.wtn.agriculture.product.model.ProductCategory;
import com.wtn.agriculture.product.repository.ProductCategoryRepository;
@Service
public class CategoryService {
    private final ProductCategoryRepository categories; private final Clock clock;
    public CategoryService(ProductCategoryRepository categories,Clock clock){this.categories=categories;this.clock=clock;}
    @Transactional(readOnly=true) public List<CategoryResponse> list(){return categories.findAll().stream().map(CategoryResponse::from).toList();}
    @Transactional(readOnly=true) public CategoryResponse get(Long id){return CategoryResponse.from(categories.findById(id).orElseThrow(CategoryNotFoundException::new));}
    @Transactional public CategoryResponse create(CategoryRequest request){if(categories.existsByNameIgnoreCase(request.name().trim()))throw new DuplicateCategoryException();try{return CategoryResponse.from(categories.saveAndFlush(new ProductCategory(request.name(),request.description(),Instant.now(clock))));}catch(DataIntegrityViolationException e){throw new DuplicateCategoryException();}}
    @Transactional public CategoryResponse update(Long id,CategoryRequest request){ProductCategory category=categories.findById(id).orElseThrow(CategoryNotFoundException::new);if(!category.getName().equalsIgnoreCase(request.name().trim())&&categories.existsByNameIgnoreCase(request.name().trim()))throw new DuplicateCategoryException();category.update(request.name(),request.description());try{categories.flush();return CategoryResponse.from(category);}catch(DataIntegrityViolationException e){throw new DuplicateCategoryException();}}
    @Transactional public void delete(Long id){ProductCategory category=categories.findById(id).orElseThrow(CategoryNotFoundException::new);try{categories.delete(category);categories.flush();}catch(DataIntegrityViolationException e){throw new CategoryInUseException();}}
}
