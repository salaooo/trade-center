package com.sala.trade.domain.valueobject;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

/**
 * 金额值对象
 * @author Trae AI
 * @since 2024-05-20
 */
public class Money {
    private static final int SCALE = 2;
    private static final RoundingMode ROUNDING_MODE = RoundingMode.HALF_UP;
    
    private final BigDecimal amount;
    
    public Money(BigDecimal amount) {
        if (amount == null) {
            throw new IllegalArgumentException("金额不能为空");
        }
        if (amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("金额不能为负数");
        }
        this.amount = amount.setScale(SCALE, ROUNDING_MODE);
    }
    
    public Money(double amount) {
        this(BigDecimal.valueOf(amount));
    }
    
    public Money(String amount) {
        this(new BigDecimal(amount));
    }
    
    public BigDecimal getAmount() {
        return amount;
    }
    
    public Money add(Money other) {
        Objects.requireNonNull(other, "其他金额不能为空");
        return new Money(this.amount.add(other.amount));
    }
    
    public Money subtract(Money other) {
        Objects.requireNonNull(other, "其他金额不能为空");
        if (this.amount.compareTo(other.amount) < 0) {
            throw new IllegalArgumentException("被减数不能小于减数");
        }
        return new Money(this.amount.subtract(other.amount));
    }
    
    public Money multiply(int multiplier) {
        if (multiplier < 0) {
            throw new IllegalArgumentException("乘数不能为负数");
        }
        return new Money(this.amount.multiply(BigDecimal.valueOf(multiplier)));
    }
    
    public Money multiply(double multiplier) {
        if (multiplier < 0) {
            throw new IllegalArgumentException("乘数不能为负数");
        }
        return new Money(this.amount.multiply(BigDecimal.valueOf(multiplier)).setScale(SCALE, ROUNDING_MODE));
    }
    
    public Money divide(int divisor) {
        if (divisor <= 0) {
            throw new IllegalArgumentException("除数必须大于0");
        }
        return new Money(this.amount.divide(BigDecimal.valueOf(divisor), SCALE, ROUNDING_MODE));
    }
    
    public boolean isGreaterThan(Money other) {
        Objects.requireNonNull(other, "其他金额不能为空");
        return this.amount.compareTo(other.amount) > 0;
    }
    
    public boolean isGreaterThanOrEqualTo(Money other) {
        Objects.requireNonNull(other, "其他金额不能为空");
        return this.amount.compareTo(other.amount) >= 0;
    }
    
    public boolean isLessThan(Money other) {
        Objects.requireNonNull(other, "其他金额不能为空");
        return this.amount.compareTo(other.amount) < 0;
    }
    
    public boolean isLessThanOrEqualTo(Money other) {
        Objects.requireNonNull(other, "其他金额不能为空");
        return this.amount.compareTo(other.amount) <= 0;
    }
    
    public boolean isEqualTo(Money other) {
        if (other == null) {
            return false;
        }
        return this.amount.compareTo(other.amount) == 0;
    }
    
    public boolean isZero() {
        return this.amount.compareTo(BigDecimal.ZERO) == 0;
    }
    
    public boolean isPositive() {
        return this.amount.compareTo(BigDecimal.ZERO) > 0;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Money money = (Money) o;
        return amount.equals(money.amount);
    }
    
    @Override
    public int hashCode() {
        return amount.hashCode();
    }
    
    @Override
    public String toString() {
        return amount.toString();
    }
    
    public static Money zero() {
        return new Money(BigDecimal.ZERO);
    }
}