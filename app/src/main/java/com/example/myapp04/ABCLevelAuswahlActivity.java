package com.example.myapp04;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.ImageView;

public class ABCLevelAuswahlActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_abc_level_auswahl);

        ImageView level1 = findViewById(R.id.ABCLevel1);

        level1.setOnClickListener(v -> {
            Intent intent = new Intent(ABCLevelAuswahlActivity.this, ABCLevel1.class);
            startActivity(intent);
        });

        ImageView level2 = findViewById(R.id.ABCLevel2);

        level2.setOnClickListener(v -> {
            Intent intent = new Intent(ABCLevelAuswahlActivity.this, ABCLevel2.class);
            startActivity(intent);
        });

        ImageView pfeilZuruck =findViewById(R.id.pfeilZuruck);

        pfeilZuruck.setOnClickListener(v -> {
            finish();
        });

        //TODO: Einstellungen sobald implementiert hinzufügen

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}