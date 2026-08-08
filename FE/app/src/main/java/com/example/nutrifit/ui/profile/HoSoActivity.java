package com.example.nutrifit.ui.profile;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import com.example.nutrifit.R;
import com.example.nutrifit.ui.auth.LoginActivity;
import com.example.nutrifit.ui.home.HomeActivity;
import com.example.nutrifit.ui.nutrition.ThucDonActivity;
import com.example.nutrifit.ui.workout.BaiTapActivity;
import com.example.nutrifit.ui.workout.LichTapActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;

public class HoSoActivity extends AppCompatActivity {

    private TextView tvThongTinCaNhan, tvChinhSuaMucTieu, tvCaiDatThongBao;
    private MaterialButton btnDangXuat;
    private BottomNavigationView bottomNav;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ho_so);

        // 1. Ánh xạ ID
        initViews();

        // 2. Setup Bottom Navigation
        setupBottomNavigation();

        // 3. Sự kiện chuyển màn hình (dùng Lambda cho ngắn gọn)
        tvThongTinCaNhan.setOnClickListener(v -> openActivity(ThongTinCaNhanActivity.class));
        tvChinhSuaMucTieu.setOnClickListener(v -> openActivity(ChinhSuaMucTieuActivity.class));
        tvCaiDatThongBao.setOnClickListener(v -> openActivity(CaiDatThongBaoActivity.class));

        // Đăng xuất
        btnDangXuat.setOnClickListener(v -> {
            Intent intent = new Intent(HoSoActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
    }

    private void initViews() {
        tvThongTinCaNhan = findViewById(R.id.tvThongTinCaNhan);
        tvChinhSuaMucTieu = findViewById(R.id.tvChinhSuaMucTieu);
        tvCaiDatThongBao = findViewById(R.id.tvCaiDatThongBao);
        btnDangXuat = findViewById(R.id.btnDangXuat);
        bottomNav = findViewById(R.id.bottomNavigation);
    }

    // Hàm phụ giúp mở Activity ngắn gọn
    private void openActivity(Class<?> targetActivity) {
        startActivity(new Intent(HoSoActivity.this, targetActivity));
    }

    private void setupBottomNavigation() {
        bottomNav.setSelectedItemId(R.id.nav_profile);
        bottomNav.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();

            if (itemId == R.id.nav_home) {
                openActivity(HomeActivity.class);
                overridePendingTransition(0, 0);
                return true;
            } else if (itemId == R.id.nav_food) {
                openActivity(ThucDonActivity.class);
                overridePendingTransition(0, 0);
                return true;
            } else if (itemId == R.id.nav_schedule) {
                openActivity(LichTapActivity.class);
                overridePendingTransition(0, 0);
                return true;
            } else if (itemId == R.id.nav_workout) {
                openActivity(BaiTapActivity.class);
                overridePendingTransition(0, 0);
                return true;
            } else if (itemId == R.id.nav_profile) {
                return true;
            }
            return false;
        });
    }
}