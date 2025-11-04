package com.sala.trade.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sala.trade.domain.enums.OrderStatusEnum;
import com.sala.trade.domain.enums.TradeSceneEnum;
import com.sala.trade.domain.enums.TradeTypeEnum;
import com.sala.trade.domain.valueobject.Money;
import com.sala.trade.domain.valueobject.Address;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 订单实体
 * @author Trae AI
 * @since 2024-05-20
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("t_order")
public class Order {
    /**
     * 订单ID
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 订单号
     */
    private String orderNo;

    /**
     * 交易场景
     */
    private TradeSceneEnum tradeScene;

    /**
     * 交易类型
     */
    private TradeTypeEnum tradeType;

    /**
     * 订单状态
     */
    private OrderStatusEnum orderStatus;

    /**
     * 买家ID
     */
    private Long buyerId;

    /**
     * 买家类型
     */
    private Integer buyerType;

    /**
     * 卖家ID
     */
    private Long sellerId;

    /**
     * 店铺ID
     */
    private Long shopId;

    /**
     * 仓库ID
     */
    private Long warehouseId;

    /**
     * 收货地址
     */
    private Address shippingAddress;

    /**
     * 商品总金额
     */
    private Money totalAmount;

    /**
     * 优惠金额
     */
    private Money discountAmount;

    /**
     * 运费金额
     */
    private Money freightAmount;

    /**
     * 实付金额
     */
    private Money payAmount;

    /**
     * 订单商品列表
     */
    private List<OrderItem> orderItems;

    /**
     * 订单扩展信息（JSON格式）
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