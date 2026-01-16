package com.abdanio.devkeyvault;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.abdanio.devkeyvault.adapter.ApiAdapter;
import com.abdanio.devkeyvault.database.DatabaseHelper;
import com.abdanio.devkeyvault.model.ModelApi;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    DatabaseHelper db;
    TextView tvTotalKeys;
    RecyclerView recyclerView;
    ApiAdapter adapter;
    ArrayList<ModelApi> listApi;
    EditText etSearch; // Tambahan fitur Search

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = new DatabaseHelper(this);
        listApi = new ArrayList<>();

        tvTotalKeys = findViewById(R.id.tvTotalKeys);
        recyclerView = findViewById(R.id.recyclerView);
        FloatingActionButton btnAdd = findViewById(R.id.btnAdd);
        etSearch = findViewById(R.id.etSearch); // Pastikan ID ini ada di XML

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // 1. Load Data Awal
        loadData("");

        // 2. Fitur Search (Real-time)
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                loadData(s.toString()); // Cari saat mengetik
            }
            @Override
            public void afterTextChanged(Editable s) {}
        });

        btnAdd.setOnClickListener(v -> showFormDialog(null)); // null artinya Tambah Baru
    }

    public void loadData(String keyword) {
        listApi.clear();
        Cursor cursor = db.getAllData(); // Kamu bisa modifikasi DatabaseHelper untuk filter SQL keyword

        if (cursor.getCount() > 0) {
            while (cursor.moveToNext()) {
                String name = cursor.getString(1);
                // Filter sederhana di sisi Java
                if (name.toLowerCase().contains(keyword.toLowerCase())) {
                    listApi.add(new ModelApi(cursor.getInt(0), name, cursor.getString(2), cursor.getString(3)));
                }
            }
        }
        adapter = new ApiAdapter(this, listApi);
        recyclerView.setAdapter(adapter);
        tvTotalKeys.setText(String.valueOf(listApi.size()));
    }

    // Gabungan Dialog untuk Add dan Edit (Reusable)
    public void showFormDialog(ModelApi model) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(model == null ? "Add New Key" : "Update Key");

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(50, 40, 50, 10);

        final EditText inputName = new EditText(this);
        inputName.setHint("Service Name");
        if(model != null) inputName.setText(model.getServiceName());
        layout.addView(inputName);

        final EditText inputKey = new EditText(this);
        inputKey.setHint("API Key");
        if(model != null) inputKey.setText(model.getApiKey());
        layout.addView(inputKey);

        builder.setView(layout);
        builder.setPositiveButton("Save", (d, w) -> {
            if (model == null) {
                db.addApiKey(inputName.getText().toString(), inputKey.getText().toString(), "General");
            } else {
                db.updateData(String.valueOf(model.getId()), inputName.getText().toString(), inputKey.getText().toString(), "General");
            }
            loadData("");
        });
        builder.setNegativeButton("Cancel", null);
        builder.show();
    }

    public void deleteItem(int id) {
        db.deleteData(String.valueOf(id));
        loadData("");
        Toast.makeText(this, "Deleted", Toast.LENGTH_SHORT).show();
    }
}