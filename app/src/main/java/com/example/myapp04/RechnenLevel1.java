package com.example.myapp04;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.ImageView;
import android.widget.TextView;
import android.speech.tts.TextToSpeech;
import java.util.Locale;
import android.content.Intent;

public class RechnenLevel1 extends AppCompatActivity {

    private TextView zahl;
    private TextView seitenzahl;
    private ImageView pfeilLinks;
    private ImageView pfeilRechts;
    private ImageView lautsprecher;
    private ImageView pfeilZuruck;
    private TextToSpeech sprachausgabe;
    private ImageView homeButton;

    private final String[] zahlen = {
            "1", "2", "3", "4", "5", "6", "7",
            "8", "9", "10", "11", "12", "13", "14",
            "15" };
    private int aktuellerIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_rechnen_level_1);

        zahl = findViewById(R.id.zahl);
        seitenzahl = findViewById(R.id.seitenzahl);
        pfeilLinks = findViewById(R.id.pfeilLinks);
        pfeilRechts = findViewById(R.id.pfeilRechts);
        lautsprecher = findViewById(R.id.lautsprecher);
        pfeilZuruck = findViewById(R.id.pfeilZuruck);
        homeButton = findViewById(R.id.homeButton);
        aktualisiereAnzeige();

        sprachausgabe = new TextToSpeech(this, status -> {
            if(status == TextToSpeech.SUCCESS) {
                sprachausgabe.setLanguage(Locale.GERMAN);
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        pfeilLinks.setOnClickListener(v -> {
            if (aktuellerIndex > 0) {
                aktuellerIndex--;
                aktualisiereAnzeige();
            }
        });

        pfeilRechts.setOnClickListener(v -> {
            if (aktuellerIndex < zahlen.length - 1) {
                aktuellerIndex++;
                aktualisiereAnzeige();
            }
        });
        lautsprecher.setOnClickListener(v -> {
            sprachausgabe.speak(zahlen[aktuellerIndex],
                    TextToSpeech.QUEUE_FLUSH, null, "zahl");
        });

        pfeilZuruck.setOnClickListener( v -> {
            Intent intent = new Intent(RechnenLevel1.this, RechnenLevelAuswahl.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
            finish();
        });
        homeButton.setOnClickListener( v -> {
            Intent intent = new Intent(RechnenLevel1.this, HomeActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
            finish();
        });

        //Todo Einstellungen später hinzufügen
    }

    private void aktualisiereAnzeige() {
        zahl.setText(zahlen[aktuellerIndex]);
        seitenzahl.setText((aktuellerIndex + 1) + "/" + zahlen.length);
    }
}