package com.example.laptopapp;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class AddEditActivity extends AppCompatActivity {

    private EditText etName, etWeight;
    private Spinner spinnerManufacturer, spinnerScreenSize;
    private RadioGroup rgOS, rgColor;
    private Switch switchTouch;
    private Button btnSave;
    private android.widget.ImageButton btnBack;
    private android.widget.TextView tvHeaderTitle;
    private DatabaseHelper dbHelper;
    private int laptopId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit);

        dbHelper = new DatabaseHelper(this);

        etName = findViewById(R.id.etName);
        etWeight = findViewById(R.id.etWeight);
        spinnerManufacturer = findViewById(R.id.spinnerManufacturer);
        spinnerScreenSize = findViewById(R.id.spinnerScreenSize);
        rgOS = findViewById(R.id.rgOS);
        rgColor = findViewById(R.id.rgColor);
        switchTouch = findViewById(R.id.switchTouch);
        btnSave = findViewById(R.id.btnSave);
        btnBack = findViewById(R.id.btnBack);
        tvHeaderTitle = findViewById(R.id.tvHeaderTitle);

        btnBack.setOnClickListener(v -> finish());
        tvHeaderTitle.setText("Thêm mới Laptop");

        setupSpinners();

        if (getIntent().hasExtra("LAPTOP_ID")) {
            laptopId = getIntent().getIntExtra("LAPTOP_ID", -1);
            loadLaptopData(laptopId);
        }

        btnSave.setOnClickListener(v -> saveLaptop());
    }

    private void setupSpinners() {
        // Manufacturer Spinner
        List<String> manufacturers = new ArrayList<>();
        manufacturers.add("Apple");
        manufacturers.add("Asus");
        manufacturers.add("ThinkPad");
        manufacturers.add("Dell");
        ArrayAdapter<String> adapterMan = new ArrayAdapter<>(this, R.layout.spinner_item, manufacturers);
        adapterMan.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerManufacturer.setAdapter(adapterMan);

        // Screen Size Spinner
        List<String> sizes = new ArrayList<>();
        sizes.add("13 inch");
        sizes.add("15 inch");
        sizes.add("16 inch");
        ArrayAdapter<String> adapterSize = new ArrayAdapter<>(this, R.layout.spinner_item, sizes);
        adapterSize.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerScreenSize.setAdapter(adapterSize);
    }

    private void loadLaptopData(int id) {
        List<Laptop> laptops = dbHelper.getAllLaptops(); // inefficient but simple for now without getById
        // Better to add getById to Helper, but searching list works for small data
        Laptop laptop = null;
        for (Laptop l : laptops) {
            if (l.getId() == id) {
                laptop = l;
                break;
            }
        }

        if (laptop != null) {
            etName.setText(laptop.getName());
            etWeight.setText(String.valueOf(laptop.getWeight()));
            switchTouch.setChecked(laptop.isTouch());

            // Set Spinners
            setSpinnerSelection(spinnerManufacturer, laptop.getManufacturer());
            setSpinnerSelection(spinnerScreenSize, laptop.getScreenSize());

            // Set Radio Groups
            setRadioSelection(rgOS, laptop.getOs());
            setRadioSelection(rgColor, laptop.getColor());

            // If viewing details (clicked from list), maybe change UI title or button text?
            // Requirement: "bấm vào 1 item nó hiện thông tin chi tiết" -> Assume same form
            // for now.
            btnSave.setText("Cập nhật");
            tvHeaderTitle.setText("Chỉnh sửa Laptop");
        }
    }

    private void setSpinnerSelection(Spinner spinner, String value) {
        ArrayAdapter adapter = (ArrayAdapter) spinner.getAdapter();
        int position = adapter.getPosition(value);
        if (position >= 0) {
            spinner.setSelection(position);
        }
    }

    private void setRadioSelection(RadioGroup group, String value) {
        for (int i = 0; i < group.getChildCount(); i++) {
            RadioButton btn = (RadioButton) group.getChildAt(i);
            if (btn.getText().toString().equals(value)) {
                btn.setChecked(true);
                return;
            }
        }
    }

    private void saveLaptop() {
        String name = etName.getText().toString().trim();
        if (name.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập tên", Toast.LENGTH_SHORT).show();
            return;
        }

        String manufacturer = spinnerManufacturer.getSelectedItem().toString();
        String screenSize = spinnerScreenSize.getSelectedItem().toString();

        int selectedOsId = rgOS.getCheckedRadioButtonId();
        if (selectedOsId == -1) {
            Toast.makeText(this, "Vui lòng chọn HĐH", Toast.LENGTH_SHORT).show();
            return;
        }
        String os = ((RadioButton) findViewById(selectedOsId)).getText().toString();

        int selectedColorId = rgColor.getCheckedRadioButtonId();
        if (selectedColorId == -1) {
            Toast.makeText(this, "Vui lòng chọn màu", Toast.LENGTH_SHORT).show();
            return;
        }
        String color = ((RadioButton) findViewById(selectedColorId)).getText().toString();

        boolean isTouch = switchTouch.isChecked();

        double weight = 0;
        try {
            weight = Double.parseDouble(etWeight.getText().toString());
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Cân nặng không hợp lệ", Toast.LENGTH_SHORT).show();
            return;
        }

        Laptop laptop = new Laptop();
        laptop.setName(name);
        laptop.setManufacturer(manufacturer);
        laptop.setScreenSize(screenSize);
        laptop.setOs(os);
        laptop.setColor(color);
        laptop.setTouch(isTouch);
        laptop.setWeight(weight);

        if (laptopId != -1) {
            laptop.setId(laptopId);
            dbHelper.updateLaptop(laptop);
            Toast.makeText(this, "Đã cập nhật", Toast.LENGTH_SHORT).show();
        } else {
            dbHelper.addLaptop(laptop);
            Toast.makeText(this, "Đã thêm mới", Toast.LENGTH_SHORT).show();
        }

        finish();
    }
}
