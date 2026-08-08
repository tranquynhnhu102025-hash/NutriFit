package com.example.nutrifit.ui.profile;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.nutrifit.R;
import com.google.android.material.button.MaterialButton;

public class ChinhSuaMucTieuActivity extends AppCompatActivity {

    private ImageView btnBack;
    private MaterialButton btnLuuMucTieu;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chinh_sua_muc_tieu);

        // Ánh xạ ID
        btnBack = findViewById(R.id.btnBack);
        btnLuuMucTieu = findViewById(R.id.btnLuuMucTieu);

        // Nút quay lại
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // Đóng trang này, quay về màn hình Hồ sơ
            }
        });

        // Nút lưu thay đổi
        btnLuuMucTieu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Hiển thị thông báo lưu thành công
                Toast.makeText(ChinhSuaMucTieuActivity.this, "Đã cập nhật mục tiêu mới!", Toast.LENGTH_SHORT).show();
                finish(); // Thường thì lưu xong app sẽ tự động văng về màn hình Hồ sơ luôn cho tiện
            }
        });
    }
}