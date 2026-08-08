package com.example.nutrifit.ui.home;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.example.nutrifit.R;
import com.example.nutrifit.ui.workout.BaiTapActivity;
import com.example.nutrifit.ui.profile.HoSoActivity;
import com.example.nutrifit.ui.workout.LichTapActivity;
import com.example.nutrifit.ui.nutrition.ThucDonActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // =================================================================
        // 0. XỬ LÝ TOOLBAR DÙNG CHUNG (ĐÃ THÊM TEXTVIEW CHO M NÈ)
        // =================================================================
        TextView tvToolbarTitle = findViewById(R.id.tvToolbarTitle);
        if (tvToolbarTitle != null) {
            tvToolbarTitle.setText("Trang chủ"); // Hoặc đổi thành "NutriFit" tùy ý m
        }

        // Gọi cái Avatar mới trong Toolbar thay cho cái cũ
        View layoutAvatarToolbar = findViewById(R.id.layoutAvatarToolbar);
        if (layoutAvatarToolbar != null) {
            layoutAvatarToolbar.setVisibility(View.VISIBLE); // Đảm bảo Avatar luôn hiện ở Home
            layoutAvatarToolbar.setOnClickListener(v -> {
                startActivity(new Intent(HomeActivity.this, HoSoActivity.class));
            });
        }

        // =================================================================
        // PHẦN 1: XỬ LÝ 4 NÚT TO Ở GIỮA MÀN HÌNH (CARDVIEW)
        // =================================================================
        CardView cardThucDon = findViewById(R.id.cardThucDon);
        CardView cardBaiTap = findViewById(R.id.cardBaiTap);
        CardView cardLichTap = findViewById(R.id.cardLichTap);
        CardView cardHoSo = findViewById(R.id.cardHoSo);

        cardThucDon.setOnClickListener(v -> startActivity(new Intent(HomeActivity.this, ThucDonActivity.class)));
        cardBaiTap.setOnClickListener(v -> startActivity(new Intent(HomeActivity.this, BaiTapActivity.class)));
        cardLichTap.setOnClickListener(v -> startActivity(new Intent(HomeActivity.this, LichTapActivity.class)));
        cardHoSo.setOnClickListener(v -> startActivity(new Intent(HomeActivity.this, HoSoActivity.class)));

        // =================================================================
        // XỬ LÝ NÚT THÊM BỮA ĂN VÀ UỐNG NƯỚC
        // =================================================================
        MaterialButton btnThemBuaAn = findViewById(R.id.btnThemBuaAn);
        MaterialButton btnUongNuoc = findViewById(R.id.btnUongNuoc);

        btnThemBuaAn.setOnClickListener(v -> {
            // Tạm thời cho nhảy qua trang Thực Đơn để người dùng chọn món
            startActivity(new Intent(HomeActivity.this, ThucDonActivity.class));
        });

        btnUongNuoc.setOnClickListener(v -> {
            // Uống nước thường chỉ cần bấm nút là cộng thêm ly nước, nên dùng thông báo (Toast) là đẹp nhất
            Toast.makeText(HomeActivity.this, "Đã thêm 250ml nước! Cố lên nhé!", Toast.LENGTH_SHORT).show();
        });

        // =================================================================
        // PHẦN 2: XỬ LÝ THANH ĐIỀU HƯỚNG Ở DƯỚI ĐÁY (BOTTOM NAVIGATION)
        // =================================================================
        BottomNavigationView bottomNav = findViewById(R.id.bottomNavigation);
        if (bottomNav != null) {
            // Sáng icon "Trang chủ"
            bottomNav.setSelectedItemId(R.id.nav_home);

            // Bắt sự kiện bấm icon dưới đáy
            bottomNav.setOnItemSelectedListener(item -> {
                int itemId = item.getItemId();

                if (itemId == R.id.nav_home) {
                    // Đang ở Trang chủ rồi thì không làm gì cả
                    return true;
                }
                else if (itemId == R.id.nav_food) {
                    startActivity(new Intent(HomeActivity.this, ThucDonActivity.class));
                    overridePendingTransition(0, 0);
                    finish(); // Thêm finish() giải phóng RAM
                    return true;
                }
                else if (itemId == R.id.nav_schedule) {
                    startActivity(new Intent(HomeActivity.this, LichTapActivity.class));
                    overridePendingTransition(0, 0);
                    finish();
                    return true;
                }
                else if (itemId == R.id.nav_workout) {
                    startActivity(new Intent(HomeActivity.this, BaiTapActivity.class));
                    overridePendingTransition(0, 0);
                    finish();
                    return true;
                }
                else if (itemId == R.id.nav_profile) {
                    startActivity(new Intent(HomeActivity.this, HoSoActivity.class));
                    overridePendingTransition(0, 0);
                    finish();
                    return true;
                }
                return false;
            });
        }
    }
}