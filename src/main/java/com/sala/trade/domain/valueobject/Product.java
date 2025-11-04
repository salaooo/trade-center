package com.sala.trade.domain.valueobject;

import java.util.Objects;

/**
 * 商品值对象
 * @author Trae AI
 * @since 2024-05-20
 */
public class Product {
    private Long id;
    private String name;
    private String description;
    private Long categoryId;
    private Long brandId;
    private Long shopId;
    private Boolean isOnSale;
    private Integer stock;
    private Integer limitPerOrder;
    private String cityRestrictions;
    
    public Product(Long id, String name, String description, Long categoryId, Long brandId, Long shopId, Boolean isOnSale, Integer stock, Integer limitPerOrder, String cityRestrictions) {
        if (id == null) {
            throw new IllegalArgumentException("商品ID不能为空");
        }
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("商品名称不能为空");
        }
        if (categoryId == null) {
            throw new IllegalArgumentException("商品分类ID不能为空");
        }
        if (brandId == null) {
            throw new IllegalArgumentException("商品品牌ID不能为空");
        }
        if (shopId == null) {
            throw new IllegalArgumentException("商品所属店铺ID不能为空");
        }
        if (isOnSale == null) {
            throw new IllegalArgumentException("商品是否上架不能为空");
        }
        if (stock == null) {
            throw new IllegalArgumentException("商品库存不能为空");
        }
        if (limitPerOrder == null) {
            throw new IllegalArgumentException("商品单订单限购数量不能为空");
        }
        
        this.id = id;
        this.name = name;
        this.description = description;
        this.categoryId = categoryId;
        this.brandId = brandId;
        this.shopId = shopId;
        this.isOnSale = isOnSale;
        this.stock = stock;
        this.limitPerOrder = limitPerOrder;
        this.cityRestrictions = cityRestrictions;
    }
    
    // Getters
    public Long getId() {
        return id;
    }
    
    public String getName() {
        return name;
    }
    
    public String getDescription() {
        return description;
    }
    
    public Long getCategoryId() {
        return categoryId;
    }
    
    public Long getBrandId() {
        return brandId;
    }
    
    public Long getShopId() {
        return shopId;
    }
    
    public Boolean getIsOnSale() {
        return isOnSale;
    }
    
    public Integer getStock() {
        return stock;
    }
    
    public Integer getLimitPerOrder() {
        return limitPerOrder;
    }
    
    public String getCityRestrictions() {
        return cityRestrictions;
    }
    
    // 商品是否可以购买
    public boolean isAvailable() {
        return isOnSale && stock > 0;
    }
    
    // 检查购买数量是否超过限购
    public boolean checkLimitPerOrder(int quantity) {
        return quantity <= limitPerOrder;
    }
    
    // 检查城市是否受限
    public boolean checkCityRestriction(String city) {
        if (cityRestrictions == null || cityRestrictions.isEmpty()) {
            return true;
        }
        return cityRestrictions.contains(city);
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return id.equals(product.id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    
    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", categoryId=" + categoryId +
                ", brandId=" + brandId +
                ", shopId=" + shopId +
                ", isOnSale=" + isOnSale +
                ", stock=" + stock +
                ", limitPerOrder=" + limitPerOrder +
                '}';
    }
}