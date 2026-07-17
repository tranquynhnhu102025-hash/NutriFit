package com.example.nutrifit.ui.nutrition;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import android.view.View;
import android.widget.TextView;

import com.example.nutrifit.R;
import com.example.nutrifit.ui.home.HomeActivity;
import com.example.nutrifit.ui.profile.HoSoActivity;
import com.example.nutrifit.ui.workout.BaiTapActivity;
import com.example.nutrifit.ui.workout.LichTapActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;

public class ThucDonActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_thuc_don);

        TextView tvToolbarTitle = findViewById(R.id.tvToolbarTitle);
        if (tvToolbarTitle != null) {
            tvToolbarTitle.setText("Kế hoạch ăn uống"); // Đổi chữ theo từng trang
        }

        // TÚM CỔ CÁI AVATAR VÀ BẮT NÓ TÀNG HÌNH
        View layoutAvatarToolbar = findViewById(R.id.layoutAvatarToolbar);
        if (layoutAvatarToolbar != null) {
            // Lệnh GONE sẽ giấu tịt cái avatar đi và xóa luôn khoảng trống của nó
            layoutAvatarToolbar.setVisibility(View.GONE);
        }

        // 1. Xử lý thanh tìm kiếm món ăn
        String[] danhSachMonAn = {"Phở bò tái", "Sinh tố bơ", "Cơm ức gà luộc", "Salad cá ngừ", "Bún chả", "Cơm tấm", "Phở gà"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, danhSachMonAn);

        AutoCompleteTextView edtSearchFood = findViewById(R.id.edtSearchFood);
        if (edtSearchFood != null) {
            edtSearchFood.setAdapter(adapter);
        }

        // 2. Nút lưu thực đơn
        MaterialButton btnLuuThucDon = findViewById(R.id.btnLuuThucDon);
        if (btnLuuThucDon != null) {
            btnLuuThucDon.setOnClickListener(v -> {
                Toast.makeText(this, "Đã lưu thực đơn thành công!", Toast.LENGTH_SHORT).show();
            });
        }

        // 3. Xử lý Bottom Navigation
        BottomNavigationView bottomNav = findViewById(R.id.bottomNavigation);
        if (bottomNav != null) {
            bottomNav.setSelectedItemId(R.id.nav_food);
            bottomNav.setOnItemSelectedListener(item -> {
                int itemId = item.getItemId();
                if (itemId == R.id.nav_home) {
                    startActivity(new Intent(this, HomeActivity.class));
                    overridePendingTransition(0, 0);
                    return true;
                } else if (itemId == R.id.nav_food) {
                    return true;
                } else if (itemId == R.id.nav_schedule) {
                    startActivity(new Intent(this, LichTapActivity.class));
                    overridePendingTransition(0, 0);
                    return true;
                } else if (itemId == R.id.nav_workout) {
                    startActivity(new Intent(this, BaiTapActivity.class));
                    overridePendingTransition(0, 0);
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
