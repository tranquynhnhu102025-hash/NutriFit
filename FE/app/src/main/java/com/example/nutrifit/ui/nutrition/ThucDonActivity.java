package com.example.nutrifit.ui.nutrition;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.nutrifit.R;
import com.example.nutrifit.api.ApiService;
import com.example.nutrifit.api.RetrofitClient;
import com.example.nutrifit.models.dto.AddThucDonRequest;
import com.example.nutrifit.ui.home.HomeActivity;
import com.example.nutrifit.ui.profile.HoSoActivity;
import com.example.nutrifit.ui.workout.BaiTapActivity;
import com.example.nutrifit.ui.workout.LichTapActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ThucDonActivity extends AppCompatActivity {

    private String ngayHomNay;
    private TextView tvTongCalo;
    private ProgressBar cpvCalorie;
    private LinearLayout containerMeals;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_thuc_don);

        // Ánh xạ các UI cần thiết
        tvTongCalo = findViewById(R.id.tvTongCalo);
        cpvCalorie = findViewById(R.id.cpvCalorie);
        containerMeals = findViewById(R.id.containerMeals);

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        ngayHomNay = sdf.format(new Date());

        TextView tvToolbarTitle = findViewById(R.id.tvToolbarTitle);
        if (tvToolbarTitle != null) tvToolbarTitle.setText("Kế hoạch ăn uống");
        View layoutAvatarToolbar = findViewById(R.id.layoutAvatarToolbar);
        if (layoutAvatarToolbar != null) layoutAvatarToolbar.setVisibility(View.GONE);

        // 1. MENU 20 MÓN ĂN FITNESS ĐỂ TÌM KIẾM CHO ĐÃ
        String[] danhSachMonAn = {
                "Phở bò tái", "Phở gà", "Bún chả Hà Nội", "Bún bò Huế",
                "Cơm tấm sườn bì chả", "Cơm ức gà luộc", "Cơm gạo lứt thịt băm",
                "Salad cá ngừ", "Salad ức gà", "Salad bơ trứng",
                "Sinh tố bơ", "Sinh tố chuối", "Nước ép cần tây",
                "Sữa chua không đường", "Sữa tươi ít béo",
                "Khoai lang luộc", "Yến mạch ngâm sữa", "Trứng luộc", "Táo đỏ Mỹ", "Chuối"
        };
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, danhSachMonAn);
        AutoCompleteTextView edtSearchFood = findViewById(R.id.edtSearchFood);
        if (edtSearchFood != null) edtSearchFood.setAdapter(adapter);

        // 2. Nút Lưu Thực Đơn
        MaterialButton btnLuuThucDon = findViewById(R.id.btnLuuThucDon);
        if (btnLuuThucDon != null) {
            btnLuuThucDon.setOnClickListener(v -> {
                String tenMon = edtSearchFood.getText().toString();
                if (tenMon.isEmpty()) {
                    Toast.makeText(this, "Bạn chưa chọn món ăn kìa!", Toast.LENGTH_SHORT).show();
                    return;
                }

                SharedPreferences prefs = getSharedPreferences("UserPrefs", MODE_PRIVATE);
                int currentUserId = prefs.getInt("id_nguoi_dung", 1);

                // Lấy tên món ăn vừa nhập, gán tạm 350 calo (Sau này có thể nâng cấp tra calo động)
                AddThucDonRequest request = new AddThucDonRequest(currentUserId, ngayHomNay, tenMon, "Bữa Trưa", 350);

                ApiService apiService = RetrofitClient.getApiService();
                apiService.addThucDon(request).enqueue(new Callback<JsonObject>() {
                    @Override
                    public void onResponse(Call<JsonObject> call, Response<JsonObject> response) {
                        if (response.isSuccessful()) {
                            Toast.makeText(ThucDonActivity.this, "Đã thêm vào thực đơn!", Toast.LENGTH_SHORT).show();
                            edtSearchFood.setText(""); // Xóa ô nhập để nhập món khác
                            tinhTongCaloHomNay(); // Tính lại calo và vẽ lại danh sách
                        } else {
                            try {
                                String errBody = response.errorBody() != null ? response.errorBody().string() : "Trống";
                                Toast.makeText(ThucDonActivity.this, "Lỗi Server: " + errBody, Toast.LENGTH_LONG).show();
                            } catch (Exception e) {
                                Toast.makeText(ThucDonActivity.this, "Lỗi Code: " + response.code(), Toast.LENGTH_SHORT).show();
                            }
                        }
                    }
                    @Override
                    public void onFailure(Call<JsonObject> call, Throwable t) {
                        Toast.makeText(ThucDonActivity.this, "Lỗi mạng: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
            });
        }

        // 3. Xử lý Menu đáy
        BottomNavigationView bottomNav = findViewById(R.id.bottomNavigation);
        if (bottomNav != null) {
            bottomNav.setSelectedItemId(R.id.nav_food);
            bottomNav.setOnItemSelectedListener(item -> {
                int itemId = item.getItemId();
                if (itemId == R.id.nav_home) {
                    startActivity(new Intent(this, HomeActivity.class));
                    overridePendingTransition(0, 0); return true;
                } else if (itemId == R.id.nav_food) { return true;
                } else if (itemId == R.id.nav_schedule) {
                    startActivity(new Intent(this, LichTapActivity.class));
                    overridePendingTransition(0, 0); return true;
                } else if (itemId == R.id.nav_workout) {
                    startActivity(new Intent(this, BaiTapActivity.class));
                    overridePendingTransition(0, 0); return true;
                } else if (itemId == R.id.nav_profile) {
                    startActivity(new Intent(this, HoSoActivity.class));
                    overridePendingTransition(0, 0); return true;
                }
                return false;
            });
        }

        // Mở app lên là chạy Load dữ liệu
        tinhTongCaloHomNay();
    }

    // =========================================================
    // HÀM VẼ GIAO DIỆN VÀ TÍNH TỔNG CALO
    // =========================================================
    private void tinhTongCaloHomNay() {
        SharedPreferences prefs = getSharedPreferences("UserPrefs", MODE_PRIVATE);
        int currentUserId = prefs.getInt("id_nguoi_dung", 1);

        ApiService apiService = RetrofitClient.getApiService();
        apiService.getThucDonTheoNgay(currentUserId, ngayHomNay).enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call, Response<JsonObject> response) {
                if (response.isSuccessful() && response.body() != null) {
                    JsonObject resBody = response.body();
                    if (resBody.has("success") && resBody.get("success").getAsBoolean()) {

                        JsonArray dataArray = resBody.getAsJsonArray("data");
                        int tongCalo = 0;
                        containerMeals.removeAllViews(); // Dọn dẹp danh sách cũ

                        for (int i = 0; i < dataArray.size(); i++) {
                            JsonObject item = dataArray.get(i).getAsJsonObject();

                            int idChiTiet = item.get("idChiTiet").getAsInt();
                            String tenMon = item.has("tenMonAn") && !item.get("tenMonAn").isJsonNull() ? item.get("tenMonAn").getAsString() : "Món ăn";
                            String buaAn = item.has("buaAn") && !item.get("buaAn").isJsonNull() ? item.get("buaAn").getAsString() : "Bữa ăn";
                            int calo = item.has("calo") && !item.get("calo").isJsonNull() ? item.get("calo").getAsInt() : 0;

                            // 1. Cộng dồn calo
                            tongCalo += calo;

                            // 2. Nạp cục UI item_thuc_don vào danh sách
                            View mealView = getLayoutInflater().inflate(R.layout.item_thuc_don, null);
                            TextView tvBuaAn = mealView.findViewById(R.id.tvBuaAn);
                            TextView tvTenMonAn = mealView.findViewById(R.id.tvTenMonAn);
                            TextView tvCaloMonAn = mealView.findViewById(R.id.tvCaloMonAn);
                            ImageView btnXoa = mealView.findViewById(R.id.btnXoaMonAn);

                            tvBuaAn.setText(buaAn);
                            tvTenMonAn.setText(tenMon);
                            tvCaloMonAn.setText(calo + " kcal");

                            btnXoa.setOnClickListener(v -> xoaMonAn(idChiTiet));

                            containerMeals.addView(mealView);
                        }

                        // 3. Cập nhật con số hiển thị lên trên vòng tròn
                        tvTongCalo.setText(String.valueOf(tongCalo));
                        cpvCalorie.setProgress(tongCalo);
                    }
                }
            }
            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {}
        });
    }

    // =========================================================
    // HÀM XÓA MÓN ĂN KHI BẤM VÀO THÙNG RÁC
    // =========================================================
    private void xoaMonAn(int id) {
        ApiService apiService = RetrofitClient.getApiService();
        apiService.deleteThucDon(id).enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call, Response<JsonObject> response) {
                if(response.isSuccessful()) {
                    Toast.makeText(ThucDonActivity.this, "Đã xóa!", Toast.LENGTH_SHORT).show();
                    tinhTongCaloHomNay(); // Xóa xong tự động load lại danh sách và trừ Calo
                }
            }
            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {}
        });
    }
}