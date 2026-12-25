package com.example.myapp04;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.content.Intent;
import android.widget.ImageView;
import com.google.firebase.auth.FirebaseAuth;
import android.widget.Button;
import android.widget.TextView;
import com.google.firebase.auth.FirebaseUser;

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home);

        ImageView ABCButton = findViewById(R.id.ABCButton);
        ImageView RechnenButton = findViewById(R.id.RechnenButton);
        Button btnLogout = findViewById(R.id.btnLogout);
        TextView tvWillkommen = findViewById(R.id.HomeWillkommen);

        ABCButton.setOnClickListener(v ->{
            Intent intent = new Intent(HomeActivity.this, ABCLevelAuswahlActivity.class);
            startActivity(intent);
        });

        RechnenButton.setOnClickListener(v ->{
            Intent intent = new Intent(HomeActivity.this, RechnenLevelAuswahl.class);
            startActivity(intent);
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnLogout.setOnClickListener(v -> {
            FirebaseAuth.getInstance().signOut();
            Intent intent = new Intent(this, Register.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });

        // Reinkopiert aus main.activity Username (displayName) des eingeloggten Nutzers, Fallback auf E-Mail bzw. Intent-Extra
        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        String name;
        if (user != null) {
            name = user.getDisplayName();
            if (name == null || name.isEmpty()) {
                name = user.getEmail();
            }
        } else {
            name = getIntent().getStringExtra("username");
        }
        tvWillkommen.setText("Willkommen, " + name + "!");
    }
}