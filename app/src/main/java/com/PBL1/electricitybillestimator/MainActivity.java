package com.PBL1.electricitybillestimator;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

public class MainActivity extends AppCompatActivity {

    private EditText etUnits, etRate;
    private MaterialButton btnCalculate, btnClear, btnClearHistory;
    private TextView tvResult, tvHistoryTitle;
    private LinearLayout historyLayout;
    private ScrollView historyScroll;
    private MaterialCardView historyCard;

    private SharedPreferences prefs;
    private static final String PREF_NAME = "ElectricityHistory";
    private static final String KEY_HISTORY = "history_records";

    private static final String TAG = "MainActivity";

    // 🔹 1️⃣ onCreate
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, "onCreate called");
        Toast.makeText(this, "onCreate()", Toast.LENGTH_SHORT).show();
        setContentView(R.layout.activity_main);

        // Link UI
        etUnits = findViewById(R.id.etUnits);
        etRate = findViewById(R.id.etRate);
        btnCalculate = findViewById(R.id.btnCalculate);
        btnClear = findViewById(R.id.btnClear);
        tvResult = findViewById(R.id.resultText);
        tvHistoryTitle = findViewById(R.id.tvHistoryTitle);
        historyLayout = findViewById(R.id.historyLayout);
        historyScroll = findViewById(R.id.historyScroll);
        historyCard = findViewById(R.id.historyCard);
        btnClearHistory = findViewById(R.id.btnClearHistory);

        prefs = getSharedPreferences(PREF_NAME, MODE_PRIVATE);

        // Button actions
        btnCalculate.setOnClickListener(v -> calculateBill());
        btnClear.setOnClickListener(v -> clearAll());
        btnClearHistory.setOnClickListener(v -> clearHistory());

        loadHistory();
    }

    // 🔹 2️⃣ onStart
    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "onStart called");
        Toast.makeText(this, "onStart()", Toast.LENGTH_SHORT).show();
    }

    // 🔹 3️⃣ onResume
    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume called");
        Toast.makeText(this, "onResume()", Toast.LENGTH_SHORT).show();
    }

    // 🔹 4️⃣ onPause
    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "onPause called");
        Toast.makeText(this, "onPause()", Toast.LENGTH_SHORT).show();
    }

    // 🔹 5️⃣ onStop
    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "onStop called");
        Toast.makeText(this, "onStop()", Toast.LENGTH_SHORT).show();
    }

    // 🔹 6️⃣ onRestart
    @Override
    protected void onRestart() {
        super.onRestart();
        Log.d(TAG, "onRestart called");
        Toast.makeText(this, "onRestart()", Toast.LENGTH_SHORT).show();
    }

    // 🔹 7️⃣ onDestroy
    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy called");
        Toast.makeText(this, "onDestroy()", Toast.LENGTH_SHORT).show();
    }

    // ---------- Your Main App Logic ----------
    private void calculateBill() {
        String unitsText = etUnits.getText().toString().trim();
        String rateText = etRate.getText().toString().trim();

        if (unitsText.isEmpty() || rateText.isEmpty()) {
            Toast.makeText(this, "Please enter both fields ⚠️", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double units = Double.parseDouble(unitsText);
            double rate = Double.parseDouble(rateText);
            double bill = units * rate;

            tvResult.setText(units + " × " + rate + " = RM " + String.format("%.2f", bill));

            String record = units + " × " + rate + " = RM " + String.format("%.2f", bill);
            addToHistory(record);
            saveToPreferences(record);

            Toast.makeText(this, "Bill Calculated ✅", Toast.LENGTH_SHORT).show();
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid input ❌", Toast.LENGTH_SHORT).show();
        }
    }

    private void addToHistory(String text) {
        TextView tv = new TextView(this);
        tv.setText(text);
        tv.setTextSize(16f);
        tv.setPadding(10, 4, 10, 4);
        historyLayout.addView(tv);

        historyCard.setVisibility(View.VISIBLE);
        tvHistoryTitle.setVisibility(View.VISIBLE);
        historyScroll.post(() -> historyScroll.fullScroll(View.FOCUS_DOWN));
    }

    private void saveToPreferences(String record) {
        String existing = prefs.getString(KEY_HISTORY, "");
        String updated = record + "\n" + existing;
        prefs.edit().putString(KEY_HISTORY, updated).apply();
    }

    private void loadHistory() {
        String saved = prefs.getString(KEY_HISTORY, "");
        if (!saved.isEmpty()) {
            historyCard.setVisibility(View.VISIBLE);
            tvHistoryTitle.setVisibility(View.VISIBLE);

            String[] records = saved.split("\n");
            for (String record : records) {
                if (!record.trim().isEmpty()) {
                    addToHistory(record);
                }
            }
        }
    }

    private void clearAll() {
        etUnits.setText("");
        etRate.setText("");
        tvResult.setText("Your Bill will appear here");
        Toast.makeText(this, "Inputs Cleared 🧹", Toast.LENGTH_SHORT).show();
    }

    private void clearHistory() {
        prefs.edit().remove(KEY_HISTORY).apply();
        historyLayout.removeAllViews();
        historyCard.setVisibility(View.GONE);
        tvHistoryTitle.setVisibility(View.GONE);
        Toast.makeText(this, "History Cleared 🗑️", Toast.LENGTH_SHORT).show();
    }
}
