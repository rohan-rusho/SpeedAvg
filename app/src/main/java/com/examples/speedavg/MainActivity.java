package com.examples.speedavg;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private EditText editTextDistance, editTextTime;
    private AppCompatButton btnCalc, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textSpeedAvgResult;
    private String resultText = "";

    DecimalFormat format = new DecimalFormat("#,##0.00");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextDistance = findViewById(R.id.editTextDistance);
        editTextTime = findViewById(R.id.editTextTime);
        btnCalc = findViewById(R.id.btnCalculateSpeedAvg);
        btnCopy = findViewById(R.id.btnCopySpeedAvg);
        btnShare = findViewById(R.id.btnShareSpeedAvg);
        btnReset = findViewById(R.id.btnResetSpeedAvg);
        resultCard = findViewById(R.id.resultCardSpeedAvg);
        textSpeedAvgResult = findViewById(R.id.textSpeedAvgResult);

        resultCard.setVisibility(View.VISIBLE);
        textSpeedAvgResult.setText("Average speed will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateSpeed();
            }
        });

        btnCopy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyResult();
            }
        });

        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareResult();
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetFields();
            }
        });
    }

    private void calculateSpeed() {
        String distStr = editTextDistance.getText().toString().trim();
        String timeStr = editTextTime.getText().toString().trim();

        if (distStr.isEmpty() || timeStr.isEmpty()) {
            Toast.makeText(this, "Enter both distance and time.", Toast.LENGTH_SHORT).show();
            return;
        }
        try {
            double distance = Double.parseDouble(distStr);
            double time = Double.parseDouble(timeStr);

            if (distance <= 0 || time <= 0) {
                Toast.makeText(this, "Values must be positive.", Toast.LENGTH_SHORT).show();
                return;
            }

            double avg = distance / time;
            resultText = "Average speed: " + format.format(avg) + " km/h";
            textSpeedAvgResult.setText(resultText);

            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
            // Do not clear input on calculate
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Enter valid numbers.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("SpeedAvg Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextDistance.setText("");
        editTextTime.setText("");
        resultText = "";
        textSpeedAvgResult.setText("Average speed will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}