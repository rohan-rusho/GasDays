package com.examples.gasdays;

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

    private EditText editTextCylWeight, editTextUsedPerDay;
    private AppCompatButton btnCalc, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textGasDaysResult;
    private String resultText = "";

    DecimalFormat format = new DecimalFormat("#,##0.00");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextCylWeight = findViewById(R.id.editTextCylWeight);
        editTextUsedPerDay = findViewById(R.id.editTextUsedPerDay);
        btnCalc = findViewById(R.id.btnCalculateGasDays);
        btnCopy = findViewById(R.id.btnCopyGasDays);
        btnShare = findViewById(R.id.btnShareGasDays);
        btnReset = findViewById(R.id.btnResetGasDays);
        resultCard = findViewById(R.id.resultCardGasDays);
        textGasDaysResult = findViewById(R.id.textGasDaysResult);

        resultCard.setVisibility(View.VISIBLE);
        textGasDaysResult.setText("Cylinder usage days will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateGasDays();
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

    private void calculateGasDays() {
        String cylWeightStr = editTextCylWeight.getText().toString().trim();
        String usedStr = editTextUsedPerDay.getText().toString().trim();

        if (cylWeightStr.isEmpty() || usedStr.isEmpty()) {
            Toast.makeText(this, "Enter cylinder weight and used per day.", Toast.LENGTH_SHORT).show();
            return;
        }
        try {
            double cylWeight = Double.parseDouble(cylWeightStr);
            double usedPerDay = Double.parseDouble(usedStr);

            if (cylWeight <= 0 || usedPerDay <= 0) {
                Toast.makeText(this, "Values must be positive.", Toast.LENGTH_SHORT).show();
                return;
            }

            double days = cylWeight / usedPerDay;
            resultText = "Cylinder lasts: " + format.format(days) + " days";
            textGasDaysResult.setText(resultText);

            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Enter valid numbers.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("GasDays Result", resultText);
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
        editTextCylWeight.setText("");
        editTextUsedPerDay.setText("");
        resultText = "";
        textGasDaysResult.setText("Cylinder usage days will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}