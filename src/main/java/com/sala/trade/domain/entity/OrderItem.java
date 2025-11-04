package com.sala.trade.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sala.trade.domain.valueobject.Money;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

/**
 * 订单商品实体
 * @author Trae AI
 * @since 2024-05-20
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("t_order_item")
public class OrderItem {
    /**
     * 订单商品ID
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 订单ID
     */
    private Long orderId;

    /**
     * 商品ID
     */
    private Long productId;

    /**
     * 商品SKU ID
     */
    private Long skuId;

    /**
     * 商品名称
     */
    private String productName;

    /**
     * 商品SKU名称
     */
    private String skuName;

    /**
     * 商品图片
     */
    private String productImage;

    /**
     * 商品数量
     */
    private Integer quantity;

    /**
     * 商品单价
     */
    private Money unitPrice;

    /**
     * 商品总价
     */
    private Money totalPrice;

    /**
     * 优惠金额
     */
    private Money discountAmount;

    /**
     * 实付金额
     */
    private Money payPrice;

    /**
     * 商品分类ID
     */
    private Long categoryId;

    /**
     * 商品品牌ID
     */
    private Long brandId;

    /**
     * 仓库ID
     */
    private Long warehouseId;

    /**
     * 商品扩展信息（JSON格式）
     */
    private String extInfo;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

    /**
     * 创建人
     */
    private Long createBy;

    /**
     * 更新人
     */
    private Long updateBy;

    /**
     * 是否删除
     */
    private Boolean isDeleted;
}