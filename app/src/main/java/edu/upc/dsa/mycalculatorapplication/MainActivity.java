package edu.upc.dsa.mycalculatorapplication;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import android.widget.Button;
import android.widget.Switch;
import android.widget.TextView;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private String input = ""; // stores what user types
    private boolean isDegrees = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        Switch switchDegrees = findViewById(R.id.switchDegrees);
        Switch switchRadians = findViewById(R.id.switchRadians);
        switchDegrees.setChecked(true);

        switchDegrees.setOnCheckedChangeListener((buttonView, isChecked) -> {
            isDegrees = isChecked;
            switchRadians.setChecked(!isChecked);
        });

        switchRadians.setOnCheckedChangeListener((buttonView, isChecked) -> {
            isDegrees = !isChecked;
            switchDegrees.setChecked(!isChecked);
        });

        Button btnClear = findViewById(R.id.btnClear);
        Button btnDivide = findViewById(R.id.btnDivide);
        Button btnMultiply = findViewById(R.id.btnMultiply);
        Button btnDelete = findViewById(R.id.btnDelete);
        Button btnMinus = findViewById(R.id.btnMinus);
        Button btnPlus = findViewById(R.id.btnPlus);
        Button btnEqual = findViewById(R.id.btnEqual);
        Button btnSen = findViewById(R.id.sen);
        Button btnCos = findViewById(R.id.cos);
        Button btnTan = findViewById(R.id.tan);
        Button btnOpenParenthesis = findViewById(R.id.btnOpenParenthesis);
        Button btnCloseParenthesis = findViewById(R.id.btnCloseParenthesis);

        Button btn0 = findViewById(R.id.btn0);
        Button btn1 = findViewById(R.id.btn1);
        Button btn2 = findViewById(R.id.btn2);
        Button btn3 = findViewById(R.id.btn3);
        Button btn4 = findViewById(R.id.btn4);
        Button btn5 = findViewById(R.id.btn5);
        Button btn6 = findViewById(R.id.btn6);
        Button btn7 = findViewById(R.id.btn7);
        Button btn8 = findViewById(R.id.btn8);
        Button btn9 = findViewById(R.id.btn9);

        TextView display = findViewById(R.id.tvInput);

        btnClear.setOnClickListener(v -> {
            input = "";
            display.setText(input);
        });
        btnDivide.setOnClickListener(v -> {
            if (!input.isEmpty()) {
                input += "/";
                display.setText(input);
            }
        });
        btnMultiply.setOnClickListener(v -> {
            if (!input.isEmpty()) {
                input += "*";
                display.setText(input);
            }
        });
        btnDelete.setOnClickListener(v -> {
            if (!input.isEmpty()) {
                input = input.substring(0, input.length() - 1);
                display.setText(input);
            }
        });
        btnMinus.setOnClickListener(v -> {
            input += "-";
            display.setText(input);
        });
        btnPlus.setOnClickListener(v -> {
            if (!input.isEmpty()) {
                input += "+";
                display.setText(input);
            }
        });
        btnEqual.setOnClickListener(v -> {
            if (!input.isEmpty()) {
                double result = CalculatorResult.evaluate(input, isDegrees);
                display.setText(String.valueOf(result));
                input = String.valueOf(result);
            }
        });
        btnSen.setOnClickListener(v -> {
            input += "sen(";
            display.setText(input);
        });
        btnCos.setOnClickListener(v -> {
            input += "cos(";
            display.setText(input);
        });
        btnTan.setOnClickListener(v -> {
            input += "tan(";
            display.setText(input);
        });

        btnOpenParenthesis.setOnClickListener(v -> {
            input += "(";
            display.setText(input);
        });

        btnCloseParenthesis.setOnClickListener(v -> {
            input += ")";
            display.setText(input);
        });



        btn0.setOnClickListener(v -> {
            input += "0";
            display.setText(input);
        });
        btn1.setOnClickListener(v -> {
            input += "1";
            display.setText(input);
        });
        btn2.setOnClickListener(v -> {
            input += "2";
            display.setText(input);
        });
        btn3.setOnClickListener(v -> {
            input += "3";
            display.setText(input);
        });
        btn4.setOnClickListener(v -> {
            input += "4";
            display.setText(input);
        });
        btn5.setOnClickListener(v -> {
            input += "5";
            display.setText(input);
        });
        btn6.setOnClickListener(v -> {
            input += "6";
            display.setText(input);
        });
        btn7.setOnClickListener(v -> {
            input += "7";
            display.setText(input);
        });
        btn8.setOnClickListener(v -> {
            input += "8";
            display.setText(input);
        });
        btn9.setOnClickListener(v -> {
            input += "9";
            display.setText(input);
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

}