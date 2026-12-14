package com.example.egz062025;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private static final String NUMER_ZDAJACEGO = "00000000000";

    private TextView tvTitle;
    private android.view.View largePreview;
    private SeekBar seekBarR;
    private SeekBar seekBarG;
    private SeekBar seekBarB;
    private TextView tvValueR;
    private TextView tvValueG;
    private TextView tvValueB;
    private Button btnPobierz;
    private TextView tvPickedColor;

    private int redValue = 255;
    private int greenValue = 255;
    private int blueValue = 255;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initializeViews();
        setupListeners();
        updateLargePreview();
    }

    private void initializeViews() {
        tvTitle = findViewById(R.id.tvTitle);
        tvTitle.setText("Wzornik kolorów RGB. Wykonał " + NUMER_ZDAJACEGO);

        largePreview = findViewById(R.id.viewLargePreview);
        seekBarR = findViewById(R.id.seekBarR);
        seekBarG = findViewById(R.id.seekBarG);
        seekBarB = findViewById(R.id.seekBarB);
        tvValueR = findViewById(R.id.tvValueR);
        tvValueG = findViewById(R.id.tvValueG);
        tvValueB = findViewById(R.id.tvValueB);
        btnPobierz = findViewById(R.id.btnPobierz);
        tvPickedColor = findViewById(R.id.tvPickedColor);
    }

    private void setupListeners() {
        SeekBar.OnSeekBarChangeListener rgbChangeListener = new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                redValue = seekBarR.getProgress();
                greenValue = seekBarG.getProgress();
                blueValue = seekBarB.getProgress();

                tvValueR.setText(String.valueOf(redValue));
                tvValueG.setText(String.valueOf(greenValue));
                tvValueB.setText(String.valueOf(blueValue));

                updateLargePreview();
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        };

        seekBarR.setOnSeekBarChangeListener(rgbChangeListener);
        seekBarG.setOnSeekBarChangeListener(rgbChangeListener);
        seekBarB.setOnSeekBarChangeListener(rgbChangeListener);

        btnPobierz.setOnClickListener(v -> captureSelectedColor());
    }

    private void updateLargePreview() {
        int currentColor = Color.rgb(redValue, greenValue, blueValue);
        largePreview.setBackgroundColor(currentColor);
    }

    private void captureSelectedColor() {
        int capturedColor = Color.rgb(redValue, greenValue, blueValue);
        String formattedRgb = redValue + ", " + greenValue + ", " + blueValue;

        tvPickedColor.setBackgroundColor(capturedColor);
        tvPickedColor.setText(formattedRgb);
        tvPickedColor.setTextColor(chooseContrastingTextColor(redValue, greenValue, blueValue));
    }

    private int chooseContrastingTextColor(int r, int g, int b) {
        double luminance = (0.299 * r + 0.587 * g + 0.114 * b) / 255.0;
        return luminance > 0.5 ? Color.BLACK : Color.WHITE;
    }
}