package com.session9_btap4.dto;

import java.io.Serializable;

/**
 * Object này đại diện cho toàn bộ dữ liệu của 3 bước đăng ký.
 * Implement Serializable là một thực hành tốt khi lưu trữ đối tượng vào Session.
 */
public class ShopRegistration implements Serializable {
    private static final long serialVersionUID = 1L;

    // --- DỮ LIỆU BƯỚC 1: Thông tin cá nhân ---
    private String ownerName;
    private String email;
    private String phoneNumber;
    private String identityCard; // CMND/CCCD

    // --- DỮ LIỆU BƯỚC 2: Thông tin gian hàng ---
    private String shopName;
    private String shopAddress;
    private String businessType; // Cá nhân hoặc Doanh nghiệp
    private String taxCode;      // Mã số thuế

    // --- DỮ LIỆU BƯỚC 3: Xác nhận & Điều khoản ---
    private boolean termsAccepted;

    // --- CONSTRUCTOR ---
    public ShopRegistration() {
    }

    // --- GETTERS AND SETTERS ---
    // (Spring sử dụng các Getter/Setter này để đổ dữ liệu từ Form vào Object)

    public String getOwnerName() { return ownerName; }
    public void setOwnerName(String ownerName) { this.ownerName = ownerName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getIdentityCard() { return identityCard; }
    public void setIdentityCard(String identityCard) { this.identityCard = identityCard; }

    public String getShopName() { return shopName; }
    public void setShopName(String shopName) { this.shopName = shopName; }

    public String getShopAddress() { return shopAddress; }
    public void setShopAddress(String shopAddress) { this.shopAddress = shopAddress; }

    public String getBusinessType() { return businessType; }
    public void setBusinessType(String businessType) { this.businessType = businessType; }

    public String getTaxCode() { return taxCode; }
    public void setTaxCode(String taxCode) { this.taxCode = taxCode; }

    public boolean isTermsAccepted() { return termsAccepted; }
    public void setTermsAccepted(boolean termsAccepted) { this.termsAccepted = termsAccepted; }

    // Ghi đè toString để dễ dàng debug/log dữ liệu ở Bước 3
    @Override
    public String toString() {
        return "ShopRegistration{" +
                "ownerName='" + ownerName + '\'' +
                ", shopName='" + shopName + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
