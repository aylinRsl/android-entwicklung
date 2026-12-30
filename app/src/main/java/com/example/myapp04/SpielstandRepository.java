package com.example.myapp04;

import android.util.Log;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FieldValue;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.SetOptions;

import java.util.HashMap;
import java.util.Map;

//Klasse speichert und lädt den SPielstand in Firestore
public class SpielstandRepository {
    private static final String TAG = "Spielstand";

    public interface LadeCallback {
        void onGeladen(int index);
    }

    private static FirebaseFirestore db() {
        return FirebaseFirestore.getInstance();
    }

    private static String uid() {
        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        return user != null ? user.getUid() : null;
    }

    private static DocumentReference levelDokument(String uid, String levelId) {
        return db().collection("users").document(uid).collection("fortschritt").document(levelId);
    }

    //Nach der Registrierung aufrufen: legt das Nutzer-Dokument an
    public static void benutzerAnkegen(String username, String email) {
        String uid = uid();
        if (uid == null)
            return;

        Map<String, Object> daten = new HashMap<>();
        daten.put("username", username);
        daten.put("email", email);
        daten.put("erstelltAm", FieldValue.serverTimestamp());

        db().collection("users").document(uid)
                .set(daten, SetOptions.merge())
                .addOnFailureListener(e -> Log.e(TAG, "Nutzer anlegen fehlgeschlagen", e));
    }

    //Speichert, auf welcher Seite der/die Spieler*In in einem Level ist
    public static void fortschrittSpeichern(String levelId, int index, int gesamt){
        String uid = uid();
        if (uid == null)
            return;

        Map<String, Object> daten = new HashMap<>();
        daten.put("index", index);
        daten.put("zuletztGespielt", FieldValue.serverTimestamp());
        if(index >= gesamt -1) {
            daten.put("fertig", true); //letzte Seite
        }

        levelDokument(uid, levelId)
                .set(daten, SetOptions.merge())
                .addOnFailureListener(e -> Log.e(TAG, "Speichern fehlgeschlagen: " + levelId, e));
    }

    //Lädt die zuletzt gespeicherte Seite eines Levels (wenn nichts gespeichert -> 0)
    public static void fortschrittLaden(String levelId, LadeCallback callback) {
        String uid = uid();
        if (uid == null)
            return;

        levelDokument(uid, levelId).get()
                .addOnSuccessListener(doc -> {
                    Long index = doc.getLong("index");
                    callback.onGeladen(index != null ? index.intValue(): 0);
                })
                .addOnFailureListener(e -> Log.e(TAG, "Laden fehlgeschlagen: " + levelId, e));
    }
}
