package com.example.nutrifit.ui;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

// Import thêm thư viện này cho thanh điều hướng
import com.example.nutrifit.R;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // =================================================================
        // PHẦN 1: XỬ LÝ 4 NÚT TO Ở GIỮA MÀN HÌNH (CARDVIEW)
        // =================================================================
        androidx.cardview.widget.CardView cardThucDon = findViewById(R.id.cardThucDon);
        androidx.cardview.widget.CardView cardBaiTap = findViewById(R.id.cardBaiTap);
        androidx.cardview.widget.CardView cardLichTap = findViewById(R.id.cardLichTap);
        androidx.cardview.widget.CardView cardHoSo = findViewById(R.id.cardHoSo);
        // =================================================================
        // XỬ LÝ AVATAR GÓC TRÊN CÙNG
        // =================================================================
        androidx.cardview.widget.CardView cardProfileTop = findViewById(R.id.cardProfileTop);
        cardProfileTop.setOnClickListener(v -> {
            startActivity(new Intent(HomeActivity.this, HoSoActivity.class));
        });

        // =================================================================
        // XỬ LÝ NÚT THÊM BỮA ĂN VÀ UỐNG NƯỚC
        // =================================================================
        com.google.android.material.button.MaterialButton btnThemBuaAn = findViewById(R.id.btnThemBuaAn);
        com.google.android.material.button.MaterialButton btnUongNuoc = findViewById(R.id.btnUongNuoc);

        btnThemBuaAn.setOnClickListener(v -> {
            // Tạm thời cho nhảy qua trang Thực Đơn để người dùng chọn món
            startActivity(new Intent(HomeActivity.this, ThucDonActivity.class));
        });

        btnUongNuoc.setOnClickListener(v -> {
            // Uống nước thường chỉ cần bấm nút là cộng thêm ly nước, nên dùng thông báo (Toast) là đẹp nhất
            android.widget.Toast.makeText(HomeActivity.this, "Đã thêm 250ml nước! Cố lên nhé!", android.widget.Toast.LENGTH_SHORT).show();
        });
        cardHoSo.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, HoSoActivity.class);
            startActivity(intent);
        });

        cardThucDon.setOnClickListener(v -> startActivity(new Intent(HomeActivity.this, ThucDonActivity.class)));
        cardBaiTap.setOnClickListener(v -> startActivity(new Intent(HomeActivity.this, BaiTapActivity.class)));
        cardLichTap.setOnClickListener(v -> startActivity(new Intent(HomeActivity.this, LichTapActivity.class)));


        // =================================================================
        // PHẦN 2: XỬ LÝ THANH ĐIỀU HƯỚNG Ở DƯỚI ĐÁY (BOTTOM NAVIGATION)
        // =================================================================
        BottomNavigationView bottomNav = findViewById(R.id.bottomNavigation);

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
                overridePendingTransition(0, 0); // Bỏ hiệu ứng trượt
                return true;
            }
            else if (itemId == R.id.nav_workout) {
                startActivity(new Intent(HomeActivity.this, BaiTapActivity.class));
                overridePendingTransition(0, 0);
                return true;
            }
            else if (itemId == R.id.nav_profile) {
                startActivity(new Intent(HomeActivity.this, HoSoActivity.class));
                overridePendingTransition(0, 0);
                return true;
            }

            return false;
        });
    }
}