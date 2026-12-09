package com.example.dams10;

import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class ActivitateSetari extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_activitate_setari);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }public void salveazaSetari(View view) {
        EditText dimensiune = findViewById(R.id.etDimensiune);
        EditText culoare = findViewById(R.id.etCuloare);

        try {
            int dim = Integer.parseInt(dimensiune.getText().toString());
            int cul = Color.parseColor(culoare.getText().toString());

            if (dim <= 0) {
                throw new IllegalArgumentException();
            }

            SharedPreferences sp;
            sp = getSharedPreferences("setari", MODE_PRIVATE);

            SharedPreferences.Editor editor = sp.edit();
            editor.putInt("dimensiune", dim);
            editor.putInt("culoare", cul);
            editor.commit();

            Toast.makeText(this, "Setari salvate!",
                    Toast.LENGTH_SHORT).show();

            finish();

        } catch (Exception e) {
            Toast.makeText(this, "Date invalide!",
                    Toast.LENGTH_SHORT).show();
        }
    }
}