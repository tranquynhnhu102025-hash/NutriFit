package com.example.nutrifit.ui.workout;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.nutrifit.R;
import com.example.nutrifit.ui.workout.adapters.LichTapAdapter;
import com.example.nutrifit.api.ApiService;
import com.example.nutrifit.api.RetrofitClient;
import com.example.nutrifit.models.LichTapModel;
import com.example.nutrifit.ui.home.HomeActivity;
import com.example.nutrifit.ui.nutrition.ThucDonActivity;
import com.example.nutrifit.ui.profile.HoSoActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LichTapActivity extends AppCompatActivity {

    private BottomNavigationView bottomNav;
    private FloatingActionButton fabThemLich;
    private RecyclerView rvLichTap;
    private LichTapAdapter lichTapAdapter;

    // BIẾN XỬ LÝ CHỌN NGÀY LINH ĐỘNG
    private ImageView imgChonNgay;
    private String ngayDangChon = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lich_tap);

        // 1. Ánh xạ giao diện
        bottomNav = findViewById(R.id.bottomNavigation);
        fabThemLich = findViewById(R.id.fabThemLich);
        rvLichTap = findViewById(R.id.rvLichTap);
        imgChonNgay = findViewById(R.id.imgChonNgay);

        if (rvLichTap != null) {
            rvLichTap.setLayoutManager(new LinearLayoutManager(this));
        }

        // 2. MẶC ĐỊNH: Lấy ngày hôm nay khi vừa mở trang lên
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        ngayDangChon = sdf.format(new Date());

        // 3. Cập nhật giao diện thanh lịch & Gọi API tải dữ liệu
        updateCalendarUI(ngayDangChon);
        loadDanhSachLichTap();

        // 4. BẤM VÀO ICON LỊCH ĐỂ CHỌN NGÀY
        if (imgChonNgay != null) {
            imgChonNgay.setOnClickListener(v -> {
                Calendar calendar = Calendar.getInstance();
                DatePickerDialog datePickerDialog = new DatePickerDialog(
                        this,
                        (view1, selectedYear, selectedMonth, selectedDay) -> {
                            // Ép chuẩn ngày YYYY-MM-DD
                            ngayDangChon = String.format(Locale.getDefault(), "%04d-%02d-%02d", selectedYear, selectedMonth + 1, selectedDay);

                            // Cập nhật lại UI và load lại list API
                            updateCalendarUI(ngayDangChon);
                            loadDanhSachLichTap();
                        },
                        calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH));
                datePickerDialog.show();
            });
        }

        // 5. Xử lý nút Thêm lịch (+) (ĐÃ SỬA: TRUYỀN NGÀY SANG)
        if (fabThemLich != null) {
            fabThemLich.setOnClickListener(v -> {
                Intent intent = new Intent(LichTapActivity.this, ThemLichActivity.class);
                // Truyền ngày đang chọn sang màn hình thêm
                intent.putExtra("NGAY_TRUYEN_SANG", ngayDangChon);
                startActivity(intent);
            });
        }

        // 6. Thanh điều hướng Bottom Navigation
        if (bottomNav != null) {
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

    // ================= HÀM XỬ LÝ GIAO DIỆN LỊCH ĐỘNG =================
    private void updateCalendarUI(String dateString) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
            Date selectedDate = sdf.parse(dateString);
            Calendar cal = Calendar.getInstance();
            if (selectedDate != null) cal.setTime(selectedDate);

            android.widget.TextView tvThangNam = findViewById(R.id.tvThangNam);
            if (tvThangNam != null) {
                tvThangNam.setText("Tháng " + (cal.get(Calendar.MONTH) + 1) + ", " + cal.get(Calendar.YEAR));
            }

            int dayOfWeek = cal.get(Calendar.DAY_OF_WEEK);
            int offset = dayOfWeek == Calendar.SUNDAY ? -6 : Calendar.MONDAY - dayOfWeek;
            cal.add(Calendar.DAY_OF_MONTH, offset);

            int[] cardIds = {R.id.cardDay1, R.id.cardDay2, R.id.cardDay3, R.id.cardDay4, R.id.cardDay5, R.id.cardDay6, R.id.cardDay7};
            int[] dayNameIds = {R.id.tvDayName1, R.id.tvDayName2, R.id.tvDayName3, R.id.tvDayName4, R.id.tvDayName5, R.id.tvDayName6, R.id.tvDayName7};
            int[] dateIds = {R.id.tvDate1, R.id.tvDate2, R.id.tvDate3, R.id.tvDate4, R.id.tvDate5, R.id.tvDate6, R.id.tvDate7};

            for (int i = 0; i < 7; i++) {
                String currentDateStr = sdf.format(cal.getTime());
                boolean isSelected = currentDateStr.equals(dateString);

                androidx.cardview.widget.CardView card = findViewById(cardIds[i]);
                android.widget.TextView tvDayName = findViewById(dayNameIds[i]);
                android.widget.TextView tvDate = findViewById(dateIds[i]);

                if (card != null && tvDayName != null && tvDate != null) {
                    tvDate.setText(String.valueOf(cal.get(Calendar.DAY_OF_MONTH)));

                    if (isSelected) {
                        card.setCardBackgroundColor(android.graphics.Color.parseColor("#10B981"));
                        card.setCardElevation(4f * getResources().getDisplayMetrics().density);
                        tvDayName.setTextColor(android.graphics.Color.parseColor("#D1FAE5"));
                        tvDate.setTextColor(android.graphics.Color.parseColor("#FFFFFF"));
                    } else {
                        card.setCardBackgroundColor(android.graphics.Color.TRANSPARENT);
                        card.setCardElevation(0f);
                        tvDayName.setTextColor(android.graphics.Color.parseColor("#94A3B8"));
                        tvDate.setTextColor(android.graphics.Color.parseColor("#64748B"));
                    }

                    // Cho phép click ngay trên thứ để đổi ngày
                    final String clickDate = currentDateStr;
                    card.setOnClickListener(v -> {
                        ngayDangChon = clickDate;
                        updateCalendarUI(ngayDangChon);
                        loadDanhSachLichTap();
                    });
                }
                cal.add(Calendar.DAY_OF_MONTH, 1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= HÀM GỌI API ĐÚNG CHUẨN VỚI BACKEND C# =================
    private void loadDanhSachLichTap() {
        SharedPreferences sharedPreferences = getSharedPreferences("UserPrefs", MODE_PRIVATE);
        int currentUserId = sharedPreferences.getInt("id_nguoi_dung", 1);

        ApiService apiService = RetrofitClient.getApiService();

        apiService.getLichTapTheoNgay(currentUserId, ngayDangChon).enqueue(new Callback<com.example.nutrifit.models.dto.LichTapResponse>() {
            @Override
            public void onResponse(Call<com.example.nutrifit.models.dto.LichTapResponse> call, Response<com.example.nutrifit.models.dto.LichTapResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    if (response.body().isSuccess()) {
                        List<LichTapModel> danhSach = response.body().getData();

                        if (danhSach != null && !danhSach.isEmpty()) {
                            lichTapAdapter = new LichTapAdapter(danhSach);
                            if (rvLichTap != null) rvLichTap.setAdapter(lichTapAdapter);
                        } else {
                            if (rvLichTap != null) rvLichTap.setAdapter(null); // Xóa trắng màn hình nếu ko có
                        }
                    } else {
                        if (rvLichTap != null) rvLichTap.setAdapter(null);
                    }
                }
            }

            @Override
            public void onFailure(Call<com.example.nutrifit.models.dto.LichTapResponse> call, Throwable t) {
                Toast.makeText(LichTapActivity.this, "Lỗi mạng: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        // ĐÃ SỬA: Cập nhật lại giao diện đúng ngày đang chọn khi quay về
        if (ngayDangChon != null && !ngayDangChon.isEmpty()) {
            updateCalendarUI(ngayDangChon);
        }
        loadDanhSachLichTap();
    }
}