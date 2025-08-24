package com.example.labfinal.;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText etName, etPass;
    Button btnLogin, btnReset;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.intent); // Ensure your XML file name is activity_main.xml

        // Referencing
        etName = findViewById(R.id.etName);
        etPass = findViewById(R.id.etPass);
        btnLogin = findViewById(R.id.btnOk);
        btnReset = findViewById(R.id.btnReset);

        // Login Button Click Listener
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String username = etName.getText().toString();
                String password = etPass.getText().toString();

                if (username.isEmpty() || password.isEmpty()) {
                    Toast.makeText(MainActivity.this,
                            "Please enter Username & Password", Toast.LENGTH_SHORT).show();
                } else if (username.equals("ABC") && password.equals("123")) {
                    Toast.makeText(MainActivity.this,
                            "Login Successful", Toast.LENGTH_SHORT).show();

                    // Intent to new Activity
                    Intent intent = new Intent(MainActivity.this, TemperatureTransformationApplication.class);
                    startActivity(intent);
                } else {
                    Toast.makeText(MainActivity.this,
                            "Invalid Username or Password", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Reset Button Click Listener
        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                etName.setText("");
                etPass.setText("");
                Toast.makeText(MainActivity.this,
                        "Fields Cleared", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
