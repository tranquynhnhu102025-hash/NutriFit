package com.example.nutrifit.ui.profile;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.nutrifit.R;
import com.google.android.material.button.MaterialButton;

public class ThongTinCaNhanActivity extends AppCompatActivity {

    private ImageView btnBack;
    private MaterialButton btnLuuThongTin;
    private EditText edtHoTen, edtEmail, edtChieuCao, edtCanNang;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_thong_tin_ca_nhan);

        // 1. Ánh xạ các nút và ô nhập liệu
        btnBack = findViewById(R.id.btnBack);
        btnLuuThongTin = findViewById(R.id.btnLuuThongTin);
        edtHoTen = findViewById(R.id.edtHoTen);
        edtEmail = findViewById(R.id.edtEmail);
        edtChieuCao = findViewById(R.id.edtChieuCao);
        edtCanNang = findViewById(R.id.edtCanNang);

        // 2. Xử lý khi bấm nút Mũi tên Quay lại
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // finish() lệnh cho Android đóng màn hình hiện tại lại, tự động về màn hình trước đó
                finish();
            }
        });

        // 3. Xử lý khi bấm nút Lưu
        btnLuuThongTin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Sau này bạn sẽ viết code gọi API C# để lưu dữ liệu vào MySQL ở đây
                Toast.makeText(ThongTinCaNhanActivity.this, "Đã lưu thông tin thành công!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}