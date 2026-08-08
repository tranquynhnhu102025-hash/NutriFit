package com.example.nutrifit.models.dto;

import com.google.gson.annotations.SerializedName;

public class AddThucDonRequest {

    @SerializedName("idNguoiDung")
    private int idNguoiDung;

    @SerializedName("ngay")
    private String ngay;

    // Đổi idMonAn thành tenMonAn
    @SerializedName("tenMonAn")
    private String tenMonAn;

    @SerializedName("buaAn")
    private String buaAn;

    // Đổi soLuong thành calo
    @SerializedName("calo")
    private int calo;

    public AddThucDonRequest(int idNguoiDung, String ngay, String tenMonAn, String buaAn, int calo) {
        this.idNguoiDung = idNguoiDung;
        this.ngay = ngay;
        this.tenMonAn = tenMonAn;
        this.buaAn = buaAn;
        this.calo = calo;
    }
}