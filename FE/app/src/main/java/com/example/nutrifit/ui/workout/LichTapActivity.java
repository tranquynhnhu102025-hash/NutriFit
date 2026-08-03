package com.example.nutrifit.ui.workout;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

import com.example.nutrifit.R;
import com.example.nutrifit.ui.home.HomeActivity;
import com.example.nutrifit.ui.nutrition.ThucDonActivity;
import com.example.nutrifit.ui.profile.HoSoActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class LichTapActivity extends AppCompatActivity {

    private BottomNavigationView bottomNav;
    private FloatingActionButton fabThemLich;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lich_tap);

        // 1. Ánh xạ các ID có sẵn trong giao diện XML mới
        bottomNav = findViewById(R.id.bottomNavigation);
        fabThemLich = findViewById(R.id.fabThemLich);

        // 2. Xử lý khi bấm nút Thêm Lịch (+) lơ lửng
        if (fabThemLich != null) {
            fabThemLich.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // Đã thay bằng lệnh Intent để nhảy sang trang ThemLichActivity
                    Intent intent = new Intent(LichTapActivity.this, ThemLichActivity.class);
                    startActivity(intent);
                }
            });
        }

        // 3. Xử lý thanh điều hướng Menu dưới đáy (Bottom Navigation)
        if (bottomNav != null) {
            // Đặt sáng icon "Lịch tập"
            bottomNav.setSelectedItemId(R.id.nav_schedule);

            bottomNav.setOnItemSelectedListener(item -> {
                int itemId = item.getItemId();

                if (itemId == R.id.nav_home) {
                    startActivity(new Intent(LichTapActivity.this, HomeActivity.class));
                    overridePendingTransition(0, 0);
                    return true;
                }
                else if (itemId == R.id.nav_food) {
                    startActivity(new Intent(LichTapActivity.this, ThucDonActivity.class));
                    overridePendingTransition(0, 0);
                    return true;
                }
                else if (itemId == R.id.nav_schedule) {
                    // Đang ở Lịch tập rồi -> Không làm gì cả
                    return true;
                }
                else if (itemId == R.id.nav_workout) {
                    startActivity(new Intent(LichTapActivity.this, BaiTapActivity.class));
                    overridePendingTransition(0, 0);
                    return true;
                }
                else if (itemId == R.id.nav_profile) {
                    startActivity(new Intent(LichTapActivity.this, HoSoActivity.class));
                    overridePendingTransition(0, 0);
                    return true;
                }
                return false;
            });
        }
    }
}