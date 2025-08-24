package com.example.labfinal;

import androidx.appcompat.app.AppCompatActivity;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private EditText etInput;
    private ListView listFont;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.temperature);

        // UI Referencing
        etInput = findViewById(R.id.etInput);
        listFont = findViewById(R.id.listFont);

        // List of font names
        final String[] fontNames = new String[]{
                "Angilla Tattoo",
                "Cantate Beveled",
                "Krinkes Decor PERSONAL",
                "Krinkes Regular PERSONAL",
                "Silent Reaction"
        };

        // Adapter for ListView
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                fontNames
        );

        listFont.setAdapter(adapter);

        // Item click listener
        listFont.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                String selectedFont = fontNames[position];
                String fontPath = "";

                switch (selectedFont) {
                    case "Angilla Tattoo":
                        fontPath = "fonts/AngillaTattoo.ttf";
                        break;
                    case "Cantate Beveled":
                        fontPath = "fonts/CantateBeveled.ttf";
                        break;
                    case "Krinkes Decor PERSONAL":
                        fontPath = "fonts/KrinkesDecorPERSONAL.ttf";
                        break;
                    case "Krinkes Regular PERSONAL":
                        fontPath = "fonts/KrinkesRegularPERSONAL.ttf";
                        break;
                    case "Silent Reaction":
                        fontPath = "fonts/SilentReaction.ttf";
                        break;
                    default:
                        Toast.makeText(MainActivity.this, "Font not found", Toast.LENGTH_SHORT).show();
                        return;
                }

                // Apply selected font to EditText
                Typeface typeface = Typeface.createFromAsset(getAssets(), fontPath);
                etInput.setTypeface(typeface);
            }
        });
    }
}
