package com.example.nutrifit.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.nutrifit.R;
import com.example.nutrifit.ui.home.HomeActivity;
import com.example.nutrifit.ui.workout.BatDauTapActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class LichTapActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_lich_tap);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 1. Kết nối Avatar với trang Hồ sơ
        View imgAvatar = findViewById(R.id.imgAvatar);
        if (imgAvatar != null) {
            imgAvatar.setOnClickListener(v -> {
                startActivity(new Intent(this, HoSoActivity.class));
            });
        }

        // 2. Mở trang thêm lịch khi nhấn dấu (+)
        View btnThemLichTapBottom = findViewById(R.id.btnThemLichTapBottom);
        if (btnThemLichTapBottom != null) {
            btnThemLichTapBottom.setOnClickListener(v -> {
                startActivity(new Intent(this, ThemLichActivity.class));
            });
        }

        // 3. Kết nối nút "Bắt đầu tập luyện" vào trang đếm giờ
        View btnBatDau = findViewById(R.id.btnBatDau);
        if (btnBatDau != null) {
            btnBatDau.setOnClickListener(v -> {
                Intent intent = new Intent(this, BatDauTapActivity.class);
                intent.putExtra("WORKOUT_NAME", "Tập Ngực & Tay sau");
                startActivity(intent);
            });
        }

        // 4. Thanh điều hướng
        BottomNavigationView bottomNav = findViewById(R.id.bottomNavigation);
        if (bottomNav != null) {
            bottomNav.setSelectedItemId(R.id.nav_workout);
            bottomNav.setOnItemSelectedListener(item -> {
                int itemId = item.getItemId();
                if (itemId == R.id.nav_home) {
                    startActivity(new Intent(this, HomeActivity.class));
                    overridePendingTransition(0, 0);
                    return true;
                } else if (itemId == R.id.nav_food) {
                    startActivity(new Intent(this, ThucDonActivity.class));
                    overridePendingTransition(0, 0);
                    return true;
                } else if (itemId == R.id.nav_workout) {
                    return true;
                } else if (itemId == R.id.nav_profile) {
                    startActivity(new Intent(this, HoSoActivity.class));
                    overridePendingTransition(0, 0);
                    return true;
                }
                return false;
            });
        }
    }
}
