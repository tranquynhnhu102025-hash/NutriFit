package com.example.nutrifit.ui.profile;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

// Import thư viện thanh điều hướng
import com.example.nutrifit.R;
import com.example.nutrifit.ui.nutrition.ThucDonActivity;
import com.example.nutrifit.ui.home.HomeActivity;
import com.example.nutrifit.ui.workout.BaiTapActivity;
import com.example.nutrifit.ui.workout.LichTapActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class HoSoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ho_so);

        // =================================================================
        // XỬ LÝ THANH ĐIỀU HƯỚNG DƯỚI ĐÁY (BOTTOM NAVIGATION)
        // =================================================================
        BottomNavigationView bottomNav = findViewById(R.id.bottomNavigation);

        // Bắt buộc sáng icon "Hồ sơ" khi ở trang này
        bottomNav.setSelectedItemId(R.id.nav_profile);

        bottomNav.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();

            if (itemId == R.id.nav_home) {
                startActivity(new Intent(HoSoActivity.this, HomeActivity.class));
                overridePendingTransition(0, 0);
                return true;
            }
            else if (itemId == R.id.nav_food) {
                startActivity(new Intent(HoSoActivity.this, ThucDonActivity.class));
                overridePendingTransition(0, 0);
                return true;
            }
            else if (itemId == R.id.nav_schedule) {
                startActivity(new Intent(HoSoActivity.this, LichTapActivity.class));
                overridePendingTransition(0, 0);
                return true;
            }
            else if (itemId == R.id.nav_workout) {
                startActivity(new Intent(HoSoActivity.this, BaiTapActivity.class));
                overridePendingTransition(0, 0);
                return true;
            }
            else if (itemId == R.id.nav_profile) {
                // Đang ở trang Hồ sơ rồi -> Không làm gì cả
                return true;
            }

            return false;
        });
    }
}