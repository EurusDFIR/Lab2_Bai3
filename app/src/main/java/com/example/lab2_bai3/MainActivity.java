package com.example.lab2_bai3;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.lab2_bai3.model.Laptop;
import com.example.lab2_bai3.model.Phone;
import com.example.lab2_bai3.model.Product;

public class MainActivity extends AppCompatActivity {
    EditText etId, etName, etBasePrice, etWarranty;
    RadioGroup rgType;
    RadioButton rbPhone, rbLaptop;
    Button btnAdd;
    RecyclerView rv;
    ProductAdapter adapter;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etId = findViewById(R.id.etId);
        etName = findViewById(R.id.etName);
        etBasePrice = findViewById(R.id.etBasePrice);
        etWarranty = findViewById(R.id.etWarranty);
        rgType = findViewById(R.id.rgType);
        rbPhone = findViewById(R.id.rbPhone);
        rbLaptop = findViewById(R.id.rbLaptop);
        btnAdd = findViewById(R.id.btnAdd);
        rv = findViewById(R.id.rvProducts);

        adapter = new ProductAdapter();
        rv.setLayoutManager(new LinearLayoutManager(this));
        rv.setAdapter(adapter);

        // Hiện/ẩn ô BH theo loại
        rgType.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.rbLaptop) {
                etWarranty.setVisibility(View.VISIBLE);
            } else {
                etWarranty.setVisibility(View.GONE);
                etWarranty.setText("");
            }
        });

        btnAdd.setOnClickListener(v -> {
            String sId = etId.getText().toString().trim();
            String name = etName.getText().toString().trim();
            String sBase = etBasePrice.getText().toString().trim();

            if (sId.isEmpty() || name.isEmpty() || sBase.isEmpty()) {
                Toast.makeText(this, "Nhập đủ mã, tên, giá gốc", Toast.LENGTH_SHORT).show();
                return;
            }

            int id; long base;
            try {
                id = Integer.parseInt(sId);
                base = Long.parseLong(sBase);
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Mã/Giá gốc không hợp lệ", Toast.LENGTH_SHORT).show();
                return;
            }

            Product p;
            if (rbPhone.isChecked()) {
                p = new Phone(id, name, base);
            } else { // Laptop
                String sW = etWarranty.getText().toString().trim();
                if (sW.isEmpty()) {
                    Toast.makeText(this, "Nhập số tháng bảo hành cho Laptop", Toast.LENGTH_SHORT).show();
                    return;
                }
                int months;
                try { months = Integer.parseInt(sW); }
                catch (NumberFormatException e) {
                    Toast.makeText(this, "Bảo hành không hợp lệ", Toast.LENGTH_SHORT).show(); return;
                }
                p = new Laptop(id, name, base, months);
            }

            adapter.add(p);
            clearForm();
        });
    }

    private void clearForm() {
        etId.setText(""); etName.setText(""); etBasePrice.setText(""); etWarranty.setText("");
        rbPhone.setChecked(true); // reset về Phone
    }
}
