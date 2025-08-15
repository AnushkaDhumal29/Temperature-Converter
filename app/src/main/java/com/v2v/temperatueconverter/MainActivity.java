package com.v2v.temperatueconverter;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import com.v2v.temperatueconverter.R;

public class MainActivity extends AppCompatActivity {

    EditText input1;
    TextView outputTemp, unit1, unit2, titleText;
    boolean isCToF = true; // Celsius to Fahrenheit mode
    ImageButton btnSwitch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        input1 = findViewById(R.id.input1);
        outputTemp = findViewById(R.id.outputTemp);
        unit1 = findViewById(R.id.unit1);
        unit2 = findViewById(R.id.unit2);
        titleText = findViewById(R.id.titleText);
        btnSwitch = findViewById(R.id.btnSwitch);
        GridLayout keypad = findViewById(R.id.keypadLayout);

        // Set up keypad buttons
        for (int i = 0; i < keypad.getChildCount(); i++) {
            View view = keypad.getChildAt(i);
            if (view instanceof Button) {
                ((Button) view).setOnClickListener(this::handleKeypadInput);
            }
        }

        // Handle unit switch
        btnSwitch.setOnClickListener(v -> {
            isCToF = !isCToF;
            updateLabels();
            calculate();
        });

        updateLabels();
    }

    private void handleKeypadInput(View v) {
        Button btn = (Button) v;
        String key = btn.getText().toString();
        String current = input1.getText().toString();

        switch (key) {
            case "C":
                input1.setText("");
                outputTemp.setText("0");
                break;

            case "X":
                if (!current.isEmpty()) {
                    input1.setText(current.substring(0, current.length() - 1));
                    calculate();
                }
                break;

            default:
                input1.setText(current + key);
                calculate();
                break;
        }
    }

    private void calculate() {
        try {
            double input = Double.parseDouble(input1.getText().toString());
            double result = isCToF ? (input * 9 / 5 + 32) : ((input - 32) * 5 / 9);
            outputTemp.setText(String.format("%.2f", result));
        } catch (Exception e) {
            outputTemp.setText("0");
        }
    }

    private void updateLabels() {
        if (isCToF) {
            titleText.setText("Celsius to Fahrenheit");
            unit1.setText("°C  Celsius");
            unit2.setText("°F  Fahrenheit");
        } else {
            titleText.setText("Fahrenheit to Celsius");
            unit1.setText("°F  Fahrenheit");
            unit2.setText("°C  Celsius");
        }
    }
}