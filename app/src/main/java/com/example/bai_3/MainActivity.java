package com.example.bai_3;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private Spinner spinnerCity;
    private EditText etCity;
    private Button btnViewWeather;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initViews();
        setupSpinner();
        setupClickListeners();
    }

    private void initViews() {
        spinnerCity = findViewById(R.id.spinnerCity);
        etCity = findViewById(R.id.etCity);
        btnViewWeather = findViewById(R.id.btnViewWeather);
    }

    private void setupSpinner() {
        // Create list of Vietnamese cities
        String[] cities = {
            "Chọn thành phố...",
            "Hà Nội",
            "Hồ Chí Minh",
            "Đà Nẵng",
            "Hải Phòng",
            "Cần Thơ",
            "Huế",
            "Nha Trang",
            "Vũng Tàu",
            "Đà Lạt",
            "Quy Nhơn"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
            this,
            android.R.layout.simple_spinner_item,
            cities
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCity.setAdapter(adapter);
    }

    private void setupClickListeners() {
        btnViewWeather.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String selectedCity = getSelectedCity();

                if (selectedCity == null || selectedCity.trim().isEmpty()) {
                    Toast.makeText(MainActivity.this,
                        "Vui lòng chọn thành phố hoặc nhập tên thành phố!",
                        Toast.LENGTH_SHORT).show();
                    return;
                }

                // Navigate to WeatherActivity
                Intent intent = new Intent(MainActivity.this, WeatherActivity.class);
                intent.putExtra("CITY_NAME", selectedCity);
                startActivity(intent);
            }
        });
    }

    private String getSelectedCity() {
        // Check if user entered city manually
        String manualCity = etCity.getText().toString().trim();
        if (!manualCity.isEmpty()) {
            return manualCity;
        }

        // Check spinner selection
        String spinnerSelection = spinnerCity.getSelectedItem().toString();
        if (!spinnerSelection.equals("Chọn thành phố...")) {
            return spinnerSelection;
        }

        return null;
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.weather_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.menu_about) {
            showAboutDialog();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    private void showAboutDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Giới thiệu ứng dụng")
                .setMessage("MY WEATHER\n\n" +
                           "Ứng dụng xem thông tin thời tiết đơn giản\n" +
                           "Phiên bản: 1.0\n" +
                           "Được phát triển bởi: Sinh viên Android\n\n" +
                           "Tính năng:\n" +
                           "- Chọn thành phố qua Spinner hoặc nhập tay\n" +
                           "- Hiển thị thông tin thời tiết giả lập\n" +
                           "- Giao diện thân thiện với người dùng")
                .setPositiveButton("Đóng", null)
                .setIcon(android.R.drawable.ic_dialog_info)
                .show();
    }
}