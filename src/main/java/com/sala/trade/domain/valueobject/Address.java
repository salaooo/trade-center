package com.sala.trade.domain.valueobject;

import java.util.Objects;

/**
 * 地址值对象
 * @author Trae AI
 * @since 2024-05-20
 */
public class Address {
    private String province;
    private String city;
    private String district;
    private String street;
    private String zipCode;
    private String contactName;
    private String contactPhone;
    
    public Address(String province, String city, String district, String street, String zipCode, String contactName, String contactPhone) {
        if (province == null || province.isEmpty()) {
            throw new IllegalArgumentException("省份不能为空");
        }
        if (city == null || city.isEmpty()) {
            throw new IllegalArgumentException("城市不能为空");
        }
        if (district == null || district.isEmpty()) {
            throw new IllegalArgumentException("区/县不能为空");
        }
        if (street == null || street.isEmpty()) {
            throw new IllegalArgumentException("街道地址不能为空");
        }
        if (zipCode == null || zipCode.isEmpty()) {
            throw new IllegalArgumentException("邮政编码不能为空");
        }
        if (contactName == null || contactName.isEmpty()) {
            throw new IllegalArgumentException("联系人姓名不能为空");
        }
        if (contactPhone == null || contactPhone.isEmpty()) {
            throw new IllegalArgumentException("联系人电话不能为空");
        }
        
        this.province = province;
        this.city = city;
        this.district = district;
        this.street = street;
        this.zipCode = zipCode;
        this.contactName = contactName;
        this.contactPhone = contactPhone;
    }
    
    // Getters
    public String getProvince() {
        return province;
    }
    
    public String getCity() {
        return city;
    }
    
    public String getDistrict() {
        return district;
    }
    
    public String getStreet() {
        return street;
    }
    
    public String getZipCode() {
        return zipCode;
    }
    
    public String getContactName() {
        return contactName;
    }
    
    public String getContactPhone() {
        return contactPhone;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Address address = (Address) o;
        return province.equals(address.province) &&
                city.equals(address.city) &&
                district.equals(address.district) &&
                street.equals(address.street) &&
                zipCode.equals(address.zipCode) &&
                contactName.equals(address.contactName) &&
                contactPhone.equals(address.contactPhone);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(province, city, district, street, zipCode, contactName, contactPhone);
    }
    
    @Override
    public String toString() {
        return province + " " + city + " " + district + " " + street + "(" + zipCode + ") " + contactName + " " + contactPhone;
    }
}