package com.example.hcmk24cntt1_caotatthanh.dto;

import jakarta.validation.constraints.NotBlank;

public class ProfileRequest {
    @NotBlank
    private String fullName;
    private String phone;
    private String address;
    private String avatar;

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getAvatar() { return avatar; }
    public void setAvatar(String avatar) { this.avatar = avatar; }
}
