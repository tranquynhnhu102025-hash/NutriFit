package com.example.nutrifit.ui;

import android.app.TimePickerDialog;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.nutrifit.R;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import java.util.Locale;

public class ThemLichActivity extends AppCompatActivity {

    private EditText edtTenBaiTap, edtThoiGian, edtMoTa;
    private TextView tvChonGio;
    private MaterialButton btnLuuLich;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_them_lich);

        // Ánh xạ View
        edtTenBaiTap = findViewById(R.id.edtTenBaiTap);
        edtThoiGian = findViewById(R.id.edtThoiGian);
        edtMoTa = findViewById(R.id.edtMoTa);
        tvChonGio = findViewById(R.id.tvChonGio);
        btnLuuLich = findViewById(R.id.btnLuuLich);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        // Xử lý chọn giờ
        tvChonGio.setOnClickListener(v -> {
            Calendar calendar = Calendar.getInstance();
            int hour = calendar.get(Calendar.HOUR_OF_DAY);
            int minute = calendar.get(Calendar.MINUTE);

            TimePickerDialog timePickerDialog = new TimePickerDialog(this,
                    (view, hourOfDay, minuteOfHour) -> {
                        String time = String.format(Locale.getDefault(), "%02d:%02d", hourOfDay, minuteOfHour);
                        tvChonGio.setText(time);
                    }, hour, minute, true);
            timePickerDialog.show();
        });

        btnLuuLich.setOnClickListener(v -> {
            String ten = edtTenBaiTap.getText().toString().trim();
            String thoiGian = edtThoiGian.getText().toString().trim();
            String moTa = edtMoTa.getText().toString().trim();
            String gio = tvChonGio.getText().toString().trim();

            if (ten.isEmpty() || thoiGian.isEmpty() || gio.isEmpty() || gio.equals("Chọn giờ (VD: 08:00)")) {
                Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Đã lưu lịch tập: " + ten + " lúc " + gio, Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }
}
