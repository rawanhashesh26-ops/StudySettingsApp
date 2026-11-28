package com.example.studysettingsapp;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private static final String PREF_NAME = "StudySettingsPrefs";
    private static final String KEY_LANG = "language";
    private static final String KEY_TEXT_SIZE = "text_size";

    private LinearLayout innerLayout;
    private TextView tvTitle, tvContent, tvLangLabel, tvSizeLabel;
    private RadioGroup rgLanguage, rgTextSize;
    private RadioButton rbEnglish, rbArabic, rbSmall, rbMedium, rbLarge;
    private Button btnSave;

    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        innerLayout = findViewById(R.id.innerLayout);
        tvTitle = findViewById(R.id.tvTitle);
        tvContent = findViewById(R.id.tvContent);
        tvLangLabel = findViewById(R.id.tvLangLabel);
        tvSizeLabel = findViewById(R.id.tvSizeLabel);

        rgLanguage = findViewById(R.id.rgLanguage);
        rgTextSize = findViewById(R.id.rgTextSize);

        rbEnglish = findViewById(R.id.rbEnglish);
        rbArabic = findViewById(R.id.rbArabic);

        rbSmall = findViewById(R.id.rbSmall);
        rbMedium = findViewById(R.id.rbMedium);
        rbLarge = findViewById(R.id.rbLarge);

        btnSave = findViewById(R.id.btnSave);

        sharedPreferences = getSharedPreferences(PREF_NAME, MODE_PRIVATE);

        loadAndApplySettings();

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveSettings();
            }
        });
    }

    private void loadAndApplySettings() {
        String savedLang = sharedPreferences.getString(KEY_LANG, "en");
        String savedSize = sharedPreferences.getString(KEY_TEXT_SIZE, "medium");

        if ("ar".equals(savedLang)) {
            rbArabic.setChecked(true);
        } else {
            rbEnglish.setChecked(true);
        }

        if ("small".equals(savedSize)) {
            rbSmall.setChecked(true);
        } else if ("large".equals(savedSize)) {
            rbLarge.setChecked(true);
        } else {
            rbMedium.setChecked(true);
        }

        applyLanguage(savedLang);
        applyTextSize(savedSize);
    }

    private void saveSettings() {
        String selectedLang = "en";
        int checkedLangId = rgLanguage.getCheckedRadioButtonId();
        if (checkedLangId == R.id.rbArabic) {
            selectedLang = "ar";
        }

        String selectedSize = "medium";
        int checkedSizeId = rgTextSize.getCheckedRadioButtonId();
        if (checkedSizeId == R.id.rbSmall) {
            selectedSize = "small";
        } else if (checkedSizeId == R.id.rbLarge) {
            selectedSize = "large";
        }

        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString(KEY_LANG, selectedLang);
        editor.putString(KEY_TEXT_SIZE, selectedSize);
        editor.apply();

        applyLanguage(selectedLang);
        applyTextSize(selectedSize);

        String toastMsg = "ar".equals(selectedLang) ? "تم حفظ الإعدادات" : "Settings saved";
        Toast.makeText(this, toastMsg, Toast.LENGTH_SHORT).show();
    }

    private void applyLanguage(String lang) {
        if ("ar".equals(lang)) {
            innerLayout.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
            tvTitle.setText("درس تعليمي");
            tvContent.setText("تخزن SharedPreferences الإعدادات البسيطة على شكل مفتاح وقيمة محلياً ليحتفظ المتعلم باللغة وحجم الخط المفضلين عند إعادة تشغيل التطبيق.");
            tvLangLabel.setText("اختر اللغة:");
            tvSizeLabel.setText("اختر حجم الخط:");
            rbSmall.setText("صغير");
            rbMedium.setText("متوسط");
            rbLarge.setText("كبير");
            btnSave.setText("حفظ الإعدادات");
        } else {
            innerLayout.setLayoutDirection(View.LAYOUT_DIRECTION_LTR);
            tvTitle.setText("Educational Lesson");
            tvContent.setText("SharedPreferences stores small key-value settings locally so learners keep their preferred language and text size across app restarts.");
            tvLangLabel.setText("Select Language:");
            tvSizeLabel.setText("Select Text Size:");
            rbSmall.setText("Small");
            rbMedium.setText("Medium");
            rbLarge.setText("Large");
            btnSave.setText("Save Settings");
        }
    }

    private void applyTextSize(String size) {
        float titleSizeSp;
        float contentSizeSp;

        if ("small".equals(size)) {
            titleSizeSp = 19f;
            contentSizeSp = 14f;
        } else if ("large".equals(size)) {
            titleSizeSp = 25f;
            contentSizeSp = 20f;
        } else {
            titleSizeSp = 22f;
            contentSizeSp = 16f;
        }

        tvTitle.setTextSize(TypedValue.COMPLEX_UNIT_SP, titleSizeSp);
        tvContent.setTextSize(TypedValue.COMPLEX_UNIT_SP, contentSizeSp);
        tvLangLabel.setTextSize(TypedValue.COMPLEX_UNIT_SP, contentSizeSp - 1f);
        tvSizeLabel.setTextSize(TypedValue.COMPLEX_UNIT_SP, contentSizeSp - 1f);
    }
}