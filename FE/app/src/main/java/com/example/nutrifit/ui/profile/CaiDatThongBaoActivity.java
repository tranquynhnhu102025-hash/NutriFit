package com.example.nutrifit.ui.profile;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.nutrifit.R;
import com.google.android.material.button.MaterialButton;

public class CaiDatThongBaoActivity extends AppCompatActivity {

    private ImageView btnBack;
    private MaterialButton btnLuuCaiDat;
    private Switch switchTapLuyen, switchUongNuoc, switchHeThong;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cai_dat_thong_bao);

        // 1. Ánh xạ ID
        btnBack = findViewById(R.id.btnBack);
        btnLuuCaiDat = findViewById(R.id.btnLuuCaiDat);
        switchTapLuyen = findViewById(R.id.switchTapLuyen);
        switchUongNuoc = findViewById(R.id.switchUongNuoc);
        switchHeThong = findViewById(R.id.switchHeThong);

        // 2. Nút quay lại
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // Đóng trang này, quay về màn hình Hồ sơ
            }
        });

        // 3. Nút lưu thay đổi
        btnLuuCaiDat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Bạn có thể viết code kiểm tra xem Switch nào đang bật ở đây:
                // boolean isTapLuyenOn = switchTapLuyen.isChecked();

                Toast.makeText(CaiDatThongBaoActivity.this, "Đã lưu cài đặt thông báo!", Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }
}