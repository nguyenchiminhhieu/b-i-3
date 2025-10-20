package com.example.bai_3;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class WeatherActivity extends AppCompatActivity {

    private TextView tvCityName, tvTemperature, tvHumidity, tvWeatherStatus, tvDescription;
    private ImageView ivWeatherIcon;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_weather);

        // Enable back button in action bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Thông tin thời tiết");
        }

        initViews();
        displayWeatherInfo();
    }

    private void initViews() {
        tvCityName = findViewById(R.id.tvCityName);
        tvTemperature = findViewById(R.id.tvTemperature);
        tvHumidity = findViewById(R.id.tvHumidity);
        tvWeatherStatus = findViewById(R.id.tvWeatherStatus);
        tvDescription = findViewById(R.id.tvDescription);
        ivWeatherIcon = findViewById(R.id.ivWeatherIcon);

        // Setup back button
        Button btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void displayWeatherInfo() {
        // Get city name from intent
        Intent intent = getIntent();
        String cityName = intent.getStringExtra("CITY_NAME");

        if (cityName == null || cityName.trim().isEmpty()) {
            cityName = "Thành phố không xác định";
        }

        // Display city name
        tvCityName.setText(cityName);

        // Generate mock weather data
        generateMockWeatherData();
    }

    private void generateMockWeatherData() {
        Random random = new Random();

        // Generate temperature (15-35°C)
        int temperature = 15 + random.nextInt(21);
        tvTemperature.setText(temperature + "°C");

        // Generate humidity (40-90%)
        int humidity = 40 + random.nextInt(51);
        tvHumidity.setText("Độ ẩm: " + humidity + "%");

        // Generate weather conditions
        String[] weatherTypes = {"Nắng", "Mây", "Mưa", "Nắng ít mây", "Mưa nhỏ"};
        String[] descriptions = {
            "Trời nắng đẹp, thích hợp đi chơi",
            "Trời nhiều mây, mát mẻ",
            "Trời mưa to, nên ở nhà",
            "Trời nắng nhẹ, có ít mây",
            "Mưa phùn nhẹ, mát mẻ"
        };

        int[] weatherIcons = {
            R.drawable.ic_sunny,        // Sunny
            R.drawable.ic_cloudy,       // Cloudy
            R.drawable.ic_rainy,        // Rainy
            R.drawable.ic_partly_sunny, // Partly sunny
            R.drawable.ic_rainy         // Light rain
        };

        int index = random.nextInt(weatherTypes.length);
        tvWeatherStatus.setText(weatherTypes[index]);
        tvDescription.setText(descriptions[index]);
        ivWeatherIcon.setImageResource(weatherIcons[index]);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.weather_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == android.R.id.home) {
            // Handle back button
            finish();
            return true;
        } else if (id == R.id.menu_about) {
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
