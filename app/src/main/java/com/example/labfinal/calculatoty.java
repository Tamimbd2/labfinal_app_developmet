package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private EditText eT;
    private float valueOne = 0, valueTwo = 0;
    private boolean addition, subtract, multiplication, division;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // UI references
        eT = findViewById(R.id.eT);

        Button button0 = findViewById(R.id.btnZero);
        Button button1 = findViewById(R.id.btnOne);
        Button button2 = findViewById(R.id.btnTwo);
        Button button3 = findViewById(R.id.btnThree);
        Button button4 = findViewById(R.id.btnFour);
        Button button5 = findViewById(R.id.btnFive);
        Button button6 = findViewById(R.id.btnSix);
        Button button7 = findViewById(R.id.btnSeven);
        Button button8 = findViewById(R.id.btnEight);
        Button button9 = findViewById(R.id.btnNine);

        Button buttonPoint = findViewById(R.id.btnPoint);
        Button buttonAdd = findViewById(R.id.btnadd);
        Button buttonSub = findViewById(R.id.btnSub);
        Button buttonMul = findViewById(R.id.btnMul);
        Button buttonDiv = findViewById(R.id.btnDiv);
        Button buttonReset = findViewById(R.id.btnReset);
        Button buttonEqual = findViewById(R.id.btnEqual);

        // Number Buttons
        View.OnClickListener numberListener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Button b = (Button) v;
                eT.append(b.getText());
            }
        };

        button0.setOnClickListener(numberListener);
        button1.setOnClickListener(numberListener);
        button2.setOnClickListener(numberListener);
        button3.setOnClickListener(numberListener);
        button4.setOnClickListener(numberListener);
        button5.setOnClickListener(numberListener);
        button6.setOnClickListener(numberListener);
        button7.setOnClickListener(numberListener);
        button8.setOnClickListener(numberListener);
        button9.setOnClickListener(numberListener);
        buttonPoint.setOnClickListener(numberListener);

        // Reset Button
        buttonReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                eT.setText("");
                valueOne = valueTwo = 0;
                addition = subtract = multiplication = division = false;
            }
        });

        // Operator Buttons
        buttonAdd.setOnClickListener(v -> prepareOperation("add"));
        buttonSub.setOnClickListener(v -> prepareOperation("sub"));
        buttonMul.setOnClickListener(v -> prepareOperation("mul"));
        buttonDiv.setOnClickListener(v -> prepareOperation("div"));

        // Equal Button
        buttonEqual.setOnClickListener(v -> calculateResult());
    }

    private void prepareOperation(String op) {
        try {
            valueOne = Float.parseFloat(eT.getText().toString());
            eT.setText("");
            addition = subtract = multiplication = division = false;

            switch (op) {
                case "add": addition = true; break;
                case "sub": subtract = true; break;
                case "mul": multiplication = true; break;
                case "div": division = true; break;
            }
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Enter a valid number first", Toast.LENGTH_SHORT).show();
        }
    }

    private void calculateResult() {
        try {
            valueTwo = Float.parseFloat(eT.getText().toString());
            float result = 0;

            if (addition) result = valueOne + valueTwo;
            else if (subtract) result = valueOne - valueTwo;
            else if (multiplication) result = valueOne * valueTwo;
            else if (division) {
                if (valueTwo != 0) result = valueOne / valueTwo;
                else {
                    Toast.makeText(this, "Cannot divide by zero", Toast.LENGTH_SHORT).show();
                    return;
                }
            }

            eT.setText(String.valueOf(result));
            addition = subtract = multiplication = division = false;
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Enter a valid number", Toast.LENGTH_SHORT).show();
        }
    }
}
