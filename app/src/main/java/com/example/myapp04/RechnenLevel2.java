package com.example.myapp04;

import android.graphics.Color;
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
import android.widget.EditText;
import java.util.Random;

public class RechnenLevel2 extends AppCompatActivity {

    private TextView aufgabe;
    private EditText antwort;
    private TextView textInDerSprechblase;
    private boolean aufgabeGeloest = false;
    private TextView seitenzahl;
    private ImageView pfeilRechts;
    private ImageView lautsprecher;
    private ImageView pfeilZuruck;
    private TextToSpeech sprachausgabe;
    private ImageView homeButton;

    private final Random random =new Random();

    private int zahl1;
    private int zahl2;
    private int ergebnis;

    private int aktuelleAufgabe = 1;
    private final int anzahlAufgaben =10;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_rechnen_level_2);

        antwort = findViewById(R.id.antwort);
        aufgabe = findViewById(R.id.aufgabe);
        textInDerSprechblase = findViewById(R.id.textInDerSprechblase);
        seitenzahl = findViewById(R.id.seitenzahl);
        pfeilRechts = findViewById(R.id.pfeilRechts);
        lautsprecher = findViewById(R.id.lautsprecher);
        pfeilZuruck = findViewById(R.id.pfeilZuruck);
        homeButton = findViewById(R.id.homeButton);
        aufgabenErstellen();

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

        pfeilRechts.setOnClickListener(v -> {
            if (aufgabeGeloest) {

                    if (aktuelleAufgabe < anzahlAufgaben) {
                        aktuelleAufgabe++;
                        aufgabenErstellen();
                    }
                } else{
                aufgabeGeloest = antwortPrüfen();
                if(aufgabeGeloest) {
                    antwort.setEnabled(false);
                }
            }
        });
        lautsprecher.setOnClickListener(v -> {
            sprachausgabe.speak(zahl1 + " plus " + zahl2,
                    TextToSpeech.QUEUE_FLUSH, null, "aufgabe");
        });

        pfeilZuruck.setOnClickListener( v -> {
            Intent intent = new Intent(RechnenLevel2.this, RechnenLevelAuswahl.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
            finish();
        });
        homeButton.setOnClickListener( v -> {
            Intent intent = new Intent(RechnenLevel2.this, HomeActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
            finish();
        });

        //Todo Einstellungen später hinzufügen
    }

    private void aufgabenErstellen() {
        zahl1 = random.nextInt(9) +1;
        zahl2 = random.nextInt(10 - zahl1) +1;
        ergebnis = zahl1 + zahl2;

        aufgabe.setText(zahl1 + "+" + zahl2);
        seitenzahl.setText(aktuelleAufgabe + "/" + anzahlAufgaben);
        antwort.setText("");
        textInDerSprechblase.setText("Löse die Aufgabe!");
        textInDerSprechblase.setTextColor(Color.parseColor("#1A237E"));
        aufgabeGeloest = false;
        antwort.setEnabled(true);
    }

    private boolean antwortPrüfen() {
        String eingabe = antwort.getText().toString();

        if (eingabe.isEmpty()) {
            textInDerSprechblase.setText("Gib eine Zahl ein!");
            textInDerSprechblase.setTextColor(Color.parseColor("#1A237E"));
            return false;
        }

        int eingegebeneZahl = Integer.parseInt(eingabe);

        if (eingegebeneZahl == ergebnis) {
            textInDerSprechblase.setText("Gut gemacht!");
            textInDerSprechblase.setTextColor(Color.parseColor("#2E7D32"));
            return true;
        } else {
            textInDerSprechblase.setText("Versuch es noch einmal!");
            textInDerSprechblase.setTextColor(Color.parseColor("#C62828"));
            return false;
        }
    }
}