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

public class ABCLevel2 extends AppCompatActivity {

    private static final String LEVEL_ID = "ABCLevel2";
    private TextView wort;
    private ImageView wortBild;
    private TextView seitenzahl;
    private ImageView pfeilLinks;
    private ImageView pfeilRechts;
    private ImageView lautsprecher;
    private ImageView pfeilZuruck;
    private TextToSpeech sprachausgabe;
    private ImageView homeButton;

    private final String[] wörter = {
            "Affe", "Bär", "Clown", "Delfin", "Elefant", "Fisch", "Giraffe",
            "Hund", "Igel", "Jacke", "Katze", "Löwe", "Maus", "Nashorn",
            "Orange", "Panda", "Qualle", "Rakete", "Sonne", "Tiger", "Uhr",
            "Vogel", "Wolke", "Xylophon", "Yeti", "Zebra" };

    private final int[] bilder = {
            R.drawable.affe,
            R.drawable.baer,
            R.drawable.clown,
            R.drawable.delfin,
            R.drawable.elefant,
            R.drawable.fisch,
            R.drawable.giraffe,
            R.drawable.hund,
            R.drawable.igel,
            R.drawable.jacke,
            R.drawable.katze,
            R.drawable.maskottchenleo,
            R.drawable.maus,
            R.drawable.nashorn,
            R.drawable.orange,
            R.drawable.panda,
            R.drawable.qualle,
            R.drawable.rakete,
            R.drawable.sonne,
            R.drawable.tiger,
            R.drawable.uhr,
            R.drawable.vogel,
            R.drawable.wolke,
            R.drawable.xylophon,
            R.drawable.yeti,
            R.drawable.zebra
    };
    private int aktuellerIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_abc_level_2);

        wort = findViewById(R.id.wort);
        wortBild = findViewById(R.id.WortBild);
        seitenzahl = findViewById(R.id.seitenzahl);
        pfeilLinks = findViewById(R.id.pfeilLinks);
        pfeilRechts = findViewById(R.id.pfeilRechts);
        lautsprecher = findViewById(R.id.lautsprecher);
        pfeilZuruck = findViewById(R.id.pfeilZuruck);
        homeButton = findViewById(R.id.homeButton);

        aktualisiereAnzeige();
        SpielstandRepository.fortschrittLaden(LEVEL_ID, index -> {
            if (aktuellerIndex == 0 && index > 0) {
                aktuellerIndex = Math.min(index, wörter.length -1 );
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
            if (aktuellerIndex < wörter.length - 1) {
                aktuellerIndex++;
                aktualisiereAnzeige();
            }
        });
        lautsprecher.setOnClickListener(v -> {
            sprachausgabe.speak(wörter[aktuellerIndex],
                    TextToSpeech.QUEUE_FLUSH, null, "wort");
        });

        pfeilZuruck.setOnClickListener( v -> {
            Intent intent = new Intent(ABCLevel2.this, ABCLevelAuswahlActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
            finish();
        });

        homeButton.setOnClickListener( v -> {
            Intent intent = new Intent(ABCLevel2.this, HomeActivity.class);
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
        SpielstandRepository.fortschrittSpeichern(LEVEL_ID, aktuellerIndex, wörter.length);
    }
    private void aktualisiereAnzeige() {
        wort.setText(wörter[aktuellerIndex]);
        wortBild.setImageResource(bilder[aktuellerIndex]);
        seitenzahl.setText((aktuellerIndex + 1) + "/" + wörter.length);
    }
}