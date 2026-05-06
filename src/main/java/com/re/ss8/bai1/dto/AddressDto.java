package com.re.ss8.bai1.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class AddressDto {

    @NotBlank(message = "Tên người nhận không được để trống hoặc chỉ có khoảng trắng")
    @Size(min = 2, max = 50, message = "Tên phải từ 2 đến 50 ký tự")
    private String receiverName;

    @NotBlank(message = "Địa chỉ chi tiết không được để trống")
    private String detailedAddress;


    public String getReceiverName() { return receiverName; }
    public void setReceiverName(String receiverName) { this.receiverName = receiverName; }

    public String getDetailedAddress() { return detailedAddress; }
    public void setDetailedAddress(String detailedAddress) { this.detailedAddress = detailedAddress; }
}