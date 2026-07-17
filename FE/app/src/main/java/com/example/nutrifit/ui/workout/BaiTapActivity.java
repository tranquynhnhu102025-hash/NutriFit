package com.example.nutrifit.ui;

import android.content.Intent;
import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.nutrifit.R;
import com.example.nutrifit.ui.home.HomeActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class BaiTapActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_bai_tap);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // =================================================================
        // KẾT NỐI VỚI TRANG TẬP LUYỆN (BatDauTapActivity)
        // =================================================================
        findViewById(R.id.cardCoNguc).setOnClickListener(v -> startWorkout("Tập Cơ Ngực"));
        findViewById(R.id.cardCoBung).setOnClickListener(v -> startWorkout("Tập Cơ Bụng"));
        findViewById(R.id.cardCoTay).setOnClickListener(v -> startWorkout("Tập Cơ Tay & Vai"));
        findViewById(R.id.cardCoChan).setOnClickListener(v -> startWorkout("Tập Cơ Chân & Mông"));
        findViewById(R.id.cardToanThan).setOnClickListener(v -> startWorkout("Cardio Toàn Thân"));


        // =================================================================
        // PHẦN 2: XỬ LÝ THANH ĐIỀU HƯỚNG DƯỚI ĐÁY
        // =================================================================
        BottomNavigationView bottomNav = findViewById(R.id.bottomNavigation);
        bottomNav.setSelectedItemId(R.id.nav_workout);

        bottomNav.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_home) {
                startActivity(new Intent(this, HomeActivity.class));
                overridePendingTransition(0, 0);
                finish();
                return true;
            } else if (itemId == R.id.nav_food) {
                startActivity(new Intent(this, ThucDonActivity.class));
                overridePendingTransition(0, 0);
                finish();
                return true;
            } else if (itemId == R.id.nav_workout) {
                return true;
            } else if (itemId == R.id.nav_profile) {
                startActivity(new Intent(this, HoSoActivity.class));
                overridePendingTransition(0, 0);
                finish();
                return true;
            }
            return false;
        });
    }

    private void startWorkout(String workoutName) {
        Intent intent = new Intent(this, BatDauTapActivity.class);
        intent.putExtra("WORKOUT_NAME", workoutName);
        startActivity(intent);
    }
}
