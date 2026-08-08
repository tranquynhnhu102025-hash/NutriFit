package com.example.nutrifit.api;

import com.example.nutrifit.models.dto.AddLichTapRequest;
import com.example.nutrifit.models.dto.AuthResponse;
import com.example.nutrifit.models.dto.BaiTapResponse;
import com.example.nutrifit.models.dto.GoogleLoginRequest;
import com.example.nutrifit.models.dto.LichTapResponse;
import com.example.nutrifit.models.dto.LoginRequest;
import com.example.nutrifit.models.dto.RegisterRequest;
import com.google.gson.JsonObject;
import retrofit2.http.Path;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;


public interface ApiService {
    @POST("auth/login") // Khớp với [HttpPost("login")] bên C#
    Call<AuthResponse> loginUser(@Body LoginRequest request);

    @POST("auth/google") // C# hôm bữa t đặt đường dẫn này
    Call<AuthResponse> loginGoogle(@Body GoogleLoginRequest request);

    @POST("auth/register")
    Call<AuthResponse> registerUser(@Body RegisterRequest request);

    @GET("BaiTap/filter")
    Call<BaiTapResponse> getBaiTapByNhomCo(@Query("nhomco") String nhomCo);

    @GET("LichTap/get-by-date")
    Call<LichTapResponse> getLichTapTheoNgay(@Query("idNguoiDung") int idNguoiDung, @Query("ngay") String ngay);

    @POST("lichtap/add")
    Call<JsonObject> addLichTap(@Body AddLichTapRequest request);

    @DELETE("LichTap/delete/{id}")
    Call<com.google.gson.JsonObject> deleteLichTap(@retrofit2.http.Path("id") int idChiTiet);

    @GET("LichTap/get-by-user")
    Call<java.util.List<com.example.nutrifit.models.LichTapModel>> getLichTapByUserId(@Query("idNguoiDung") int idNguoiDung);
    // ================== THỰC ĐƠN ==================
    // BỎ CHỮ api/ ĐI NHÉ
    @POST("ThucDon/add")
    Call<com.google.gson.JsonObject> addThucDon(@Body com.example.nutrifit.models.dto.AddThucDonRequest request);

    @GET("ThucDon/get-by-date")
    Call<com.google.gson.JsonObject> getThucDonTheoNgay(@Query("idNguoiDung") int idNguoiDung, @Query("ngay") String ngay);

    @DELETE("ThucDon/delete/{id}")
    Call<com.google.gson.JsonObject> deleteThucDon(@Path("id") int id);
}
