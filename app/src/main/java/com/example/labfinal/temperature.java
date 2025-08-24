package com.example.labfinal;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class PageTwo extends AppCompatActivity {

    private EditText enterTemp;
    private Button cToF;
    private TextView result;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_page_two); // Ensure your XML file name matches

        // Referencing UI elements
        enterTemp = findViewById(R.id.enterTemp);
        cToF = findViewById(R.id.cToF);
        result = findViewById(R.id.result);

        // Button Click Listener
        cToF.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String tempInput = enterTemp.getText().toString();

                if (tempInput.isEmpty()) {
                    Toast.makeText(PageTwo.this, "Please enter a temperature", Toast.LENGTH_SHORT).show();
                } else {
                    try {
                        double tempCelsius = Double.parseDouble(tempInput);
                        double tempFahrenheit = (tempCelsius * 1.8) + 32;

                        // Show result with degree symbol
                        result.setText(String.format("%.2f °F", tempFahrenheit));
                    } catch (NumberFormatException e) {
                        Toast.makeText(PageTwo.this, "Invalid number format", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });
    }
}
