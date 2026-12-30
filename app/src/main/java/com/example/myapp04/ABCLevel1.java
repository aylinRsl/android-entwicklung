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

public class ABCLevel1 extends AppCompatActivity {

    private TextView buchstabe;
    private TextView seitenzahl;
    private ImageView pfeilLinks;
    private ImageView pfeilRechts;
    private ImageView lautsprecher;
    private ImageView pfeilZuruck;
    private TextToSpeech sprachausgabe;
    private ImageView homeButton;

    private final String[] alphabet = {
            "A", "B", "C", "D", "E", "F", "G",
            "H", "I", "J", "K", "L", "M", "N",
            "O", "P", "Q", "R", "S", "T", "U",
            "V", "W", "X", "Y", "Z" };
    private int aktuellerIndex = 0;
    private static final String LEVEL_ID = "ABCLevel1"; //Für Spielstand speichern

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_abc_level_1);

        buchstabe = findViewById(R.id.buchstabe);
        seitenzahl = findViewById(R.id.seitenzahl);
        pfeilLinks = findViewById(R.id.pfeilLinks);
        pfeilRechts = findViewById(R.id.pfeilRechts);
        lautsprecher = findViewById(R.id.lautsprecher);
        pfeilZuruck = findViewById(R.id.pfeilZuruck);
        homeButton = findViewById(R.id.homeButton);
        aktualisiereAnzeige();

        SpielstandRepository.fortschrittLaden(LEVEL_ID, index -> {
            if (aktuellerIndex == 0 && index > 0) {
                aktuellerIndex = Math.min(index, alphabet.length -1 );
                aktualisiereAnzeige();
            }
        });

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
            if (aktuellerIndex < alphabet.length - 1) {
                aktuellerIndex++;
                aktualisiereAnzeige();
            }
            });
        lautsprecher.setOnClickListener(v -> {
            sprachausgabe.speak(alphabet[aktuellerIndex],
                    TextToSpeech.QUEUE_FLUSH, null, "buchstabe");
        });

         pfeilZuruck.setOnClickListener( v -> {
             Intent intent = new Intent(ABCLevel1.this, ABCLevelAuswahlActivity.class);
             intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
             startActivity(intent);
             finish();
    });
        homeButton.setOnClickListener( v -> {
            Intent intent = new Intent(ABCLevel1.this, HomeActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
            finish();
        });

        //Todo Einstellungen später hinzufügen
}

    @Override
    protected void onPause() {
        super.onPause();
        //Spielstand speichern, sobald das Level verlassen wird
        SpielstandRepository.fortschrittSpeichern(LEVEL_ID, aktuellerIndex, alphabet.length);
    }

    private void aktualisiereAnzeige() {
            buchstabe.setText(alphabet[aktuellerIndex]);
            seitenzahl.setText((aktuellerIndex + 1) + "/" + alphabet.length);
    }
}