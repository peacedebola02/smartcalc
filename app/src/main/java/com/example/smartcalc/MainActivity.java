package com.example.smartcalc;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView tvDisplay;
    Button btn0, btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9;
    Button btnAdd, btnSub, btnMul, btnDiv, btnEqual, btnClear;
    Button btnSin, btnCos, btnTan, btnSqrt;
    // New Bonus Buttons
    Button btnSinh, btnCosh, btnTanh, btnNcr;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvDisplay = findViewById(R.id.tvDisplay);

        btn0 = findViewById(R.id.btn0); btn1 = findViewById(R.id.btn1);
        btn2 = findViewById(R.id.btn2); btn3 = findViewById(R.id.btn3);
        btn4 = findViewById(R.id.btn4); btn5 = findViewById(R.id.btn5);
        btn6 = findViewById(R.id.btn6); btn7 = findViewById(R.id.btn7);
        btn8 = findViewById(R.id.btn8); btn9 = findViewById(R.id.btn9);

        btnAdd = findViewById(R.id.btnAdd); btnSub = findViewById(R.id.btnSub);
        btnMul = findViewById(R.id.btnMul); btnDiv = findViewById(R.id.btnDiv);
        btnEqual = findViewById(R.id.btnEqual); btnClear = findViewById(R.id.btnClear);

        btnSin = findViewById(R.id.btnSin); btnCos = findViewById(R.id.btnCos);
        btnTan = findViewById(R.id.btnTan); btnSqrt = findViewById(R.id.btnSqrt);

        btnSinh = findViewById(R.id.btnSinh); btnCosh = findViewById(R.id.btnCosh);
        btnTanh = findViewById(R.id.btnTanh); btnNcr = findViewById(R.id.btnNcr);

        // --- NUMBER CLICKS ---
        View.OnClickListener numberClickListener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Button clickedButton = (Button) v;
                tvDisplay.append(clickedButton.getText().toString());
            }
        };
        btn0.setOnClickListener(numberClickListener); btn1.setOnClickListener(numberClickListener);
        btn2.setOnClickListener(numberClickListener); btn3.setOnClickListener(numberClickListener);
        btn4.setOnClickListener(numberClickListener); btn5.setOnClickListener(numberClickListener);
        btn6.setOnClickListener(numberClickListener); btn7.setOnClickListener(numberClickListener);
        btn8.setOnClickListener(numberClickListener); btn9.setOnClickListener(numberClickListener);

        // --- OPERATOR CLICKS ---
        btnAdd.setOnClickListener(v -> tvDisplay.append(" + "));
        btnSub.setOnClickListener(v -> tvDisplay.append(" - "));
        btnMul.setOnClickListener(v -> tvDisplay.append(" * "));
        btnDiv.setOnClickListener(v -> tvDisplay.append(" / "));
        btnNcr.setOnClickListener(v -> tvDisplay.append(" nCr ")); // nCr acts like an operator

        btnClear.setOnClickListener(v -> tvDisplay.setText(""));

        // --- EQUALS BUTTON (Core Logic) ---
        btnEqual.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String screenText = tvDisplay.getText().toString();
                try {
                    String[] parts = screenText.split(" ");
                    double number1 = Double.parseDouble(parts[0]);
                    String sign = parts[1];
                    double number2 = Double.parseDouble(parts[2]);

                    double answer = 0;
                    if (sign.equals("+")) answer = number1 + number2;
                    else if (sign.equals("-")) answer = number1 - number2;
                    else if (sign.equals("*")) answer = number1 * number2;
                    else if (sign.equals("/")) {
                        if (number2 == 0) {
                            Toast.makeText(MainActivity.this, "Cannot divide by zero!", Toast.LENGTH_SHORT).show();
                            return;
                        }
                        answer = number1 / number2;
                    }
                    else if (sign.equals("nCr")) {
                        // Formula for combination: n! / (r! * (n-r)!)
                        answer = factorial((int)number1) / (factorial((int)number2) * factorial((int)(number1 - number2)));
                    }

                    tvDisplay.setText(String.valueOf(answer));

                } catch (Exception e) {
                    Toast.makeText(MainActivity.this, "Invalid format", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // --- SINGLE NUMBER SCIENTIFIC CLICKS ---
        btnSin.setOnClickListener(v -> executeScientific("sin"));
        btnCos.setOnClickListener(v -> executeScientific("cos"));
        btnTan.setOnClickListener(v -> executeScientific("tan"));
        btnSqrt.setOnClickListener(v -> executeScientific("sqrt"));
        btnSinh.setOnClickListener(v -> executeScientific("sinh"));
        btnCosh.setOnClickListener(v -> executeScientific("cosh"));
        btnTanh.setOnClickListener(v -> executeScientific("tanh"));
    }

    // Helper method to process single-number scientific operations neatly
    private void executeScientific(String operation) {
        String screenText = tvDisplay.getText().toString();
        if (screenText.isEmpty()) return;

        try {
            double number = Double.parseDouble(screenText);
            double answer = 0;

            if (operation.equals("sin")) answer = Math.sin(Math.toRadians(number));
            if (operation.equals("cos")) answer = Math.cos(Math.toRadians(number));
            if (operation.equals("tan")) answer = Math.tan(Math.toRadians(number));
            if (operation.equals("sqrt")) answer = Math.sqrt(number);
            if (operation.equals("sinh")) answer = Math.sinh(number);
            if (operation.equals("cosh")) answer = Math.cosh(number);
            if (operation.equals("tanh")) answer = Math.tanh(number);

            tvDisplay.setText(String.valueOf(answer));
        } catch (Exception e) {
            Toast.makeText(MainActivity.this, "Clear screen and enter one number first", Toast.LENGTH_SHORT).show();
        }
    }

    // A beginner Java method to calculate factorials using a simple loop
    private double factorial(int n) {
        if (n < 0) return 0;
        double fact = 1;
        for (int i = 1; i <= n; i++) {
            fact = fact * i;
        }
        return fact;
    }
}