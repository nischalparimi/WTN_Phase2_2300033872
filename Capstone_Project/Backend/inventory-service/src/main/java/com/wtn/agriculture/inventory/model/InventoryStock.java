package com.wtn.agriculture.inventory.model;
import jakarta.persistence.*;
@Entity @Table(name="inventory_stock",uniqueConstraints=@UniqueConstraint(name="uk_stock_product",columnNames="product_id"))
public class InventoryStock {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(name="product_id",nullable=false) private Long productId;
 @Column(name="owner_user_id",nullable=false) private Long ownerUserId;
 @Column(name="quantity_on_hand",nullable=false) private int quantityOnHand;
 @Column(name="reserved_quantity",nullable=false) private int reservedQuantity;
 @Column(name="low_stock_threshold",nullable=false) private int lowStockThreshold;
 @Version private long version;
 protected InventoryStock(){}
 public InventoryStock(Long productId,Long ownerUserId,int quantityOnHand,int lowStockThreshold){this.productId=productId;this.ownerUserId=ownerUserId;this.quantityOnHand=quantityOnHand;this.lowStockThreshold=lowStockThreshold;}
 public void setStock(int quantity,int threshold){if(quantity<reservedQuantity)throw new IllegalArgumentException("Quantity on hand cannot be below reserved quantity.");quantityOnHand=quantity;lowStockThreshold=threshold;}
 public boolean reserve(int amount){if(amount<1||quantityOnHand-reservedQuantity<amount)return false;reservedQuantity+=amount;return true;}
 public void release(int amount){reservedQuantity-=amount;if(reservedQuantity<0)throw new IllegalStateException("Reserved quantity cannot be negative.");}
 public void fulfill(int amount){if(amount<1||reservedQuantity<amount||quantityOnHand<amount)throw new IllegalStateException("Reservation cannot be fulfilled.");reservedQuantity-=amount;quantityOnHand-=amount;}
 public Long getId(){return id;}public Long getProductId(){return productId;}public Long getOwnerUserId(){return ownerUserId;}public int getQuantityOnHand(){return quantityOnHand;}public int getReservedQuantity(){return reservedQuantity;}public int getAvailable(){return quantityOnHand-reservedQuantity;}public int getLowStockThreshold(){return lowStockThreshold;}public long getVersion(){return version;}
}
