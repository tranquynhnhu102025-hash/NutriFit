package com.example.nutrifit.models;

import com.google.gson.annotations.SerializedName;

public class LichTapModel {

    @SerializedName("idChiTiet")
    private int idChiTiet;
    @SerializedName("gioTap")
    private String gioTap;
    @SerializedName("tenBaiTap")
    private String tenBaiTap;
    @SerializedName("moTa")
    private String moTa;
    // Getters
    public int getIdChiTiet() { return idChiTiet; }
    public String getGioTap() { return gioTap; }
    public String getTenBaiTap() { return tenBaiTap; }
    public String getMoTa() { return moTa; }
}