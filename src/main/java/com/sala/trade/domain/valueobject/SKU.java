package com.sala.trade.domain.valueobject;

import lombok.Data;

import java.util.Objects;

/**
 * SKU值对象
 * @author Trae AI
 * @since 2024-05-20
 */
@Data
public class SKU {
    private Long id;
    private Long productId;
    private String name;
    private String spec;
    private Money price;
    private Integer stock;
    private Boolean isAvailable;
    private Double weight;
    private Double volume;

    public SKU(Long id, Long productId, String name, String spec, Money price, Integer stock, Boolean isAvailable, Double weight, Double volume) {
        if (id == null) {
            throw new IllegalArgumentException("SKU ID不能为空");
        }
        if (productId == null) {
            throw new IllegalArgumentException("商品ID不能为空");
        }
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("SKU名称不能为空");
        }
        if (spec == null || spec.isEmpty()) {
            throw new IllegalArgumentException("SKU规格不能为空");
        }
        if (price == null) {
            throw new IllegalArgumentException("SKU价格不能为空");
        }
        if (stock == null) {
            throw new IllegalArgumentException("SKU库存不能为空");
        }
        if (isAvailable == null) {
            throw new IllegalArgumentException("SKU是否可用不能为空");
        }
        if (weight == null) {
            throw new IllegalArgumentException("SKU重量不能为空");
        }
        if (volume == null) {
            throw new IllegalArgumentException("SKU体积不能为空");
        }

        this.id = id;
        this.productId = productId;
        this.name = name;
        this.spec = spec;
        this.price = price;
        this.stock = stock;
        this.isAvailable = isAvailable;
        this.weight = weight;
        this.volume = volume;
    }

    // SKU是否可以购买
    public boolean canBePurchased() {
        return isAvailable && stock > 0;
    }

    // 检查购买数量是否超过库存
    public boolean checkStock(int quantity) {
        return quantity <= stock;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SKU sku = (SKU) o;
        return id.equals(sku.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "SKU{" +
                "id=" + id +
                ", productId=" + productId +
                ", name='" + name + '\'' +
                ", spec='" + spec + '\'' +
                ", price=" + price +
                ", stock=" + stock +
                ", isAvailable=" + isAvailable +
                '}';
    }
}