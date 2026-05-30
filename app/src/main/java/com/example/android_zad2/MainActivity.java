package com.example.android_zad2;

import android.os.Bundle;
import android.util.Log;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private ListView list;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        list = (ListView) findViewById(R.id.lista);
        ZarzadcaBazy zb = new ZarzadcaBazy(this);
        //zb.dodajKontakt(new Kontakt("Jan","Kowalski", "22 505 555 555"));
        //zb.dodajKontakt(new Kontakt("Jan","Nowak", "42 545 666 554"));
        //zb.dodajKontakt(new Kontakt("Tomasz","Iksinski", "112"));

        Log.d("DB", "---Wszystkie kontakty---");
        for(Kontakt k:zb.dajWszystkie()) {
            Log.d("DB", k.getNr()+" "+k.getImie()+" "+k.getNazwisko()+
                    " "+k.getTelefon());
        }

        Log.d("DB", "---Aktualizacja kontaktu---");
        Kontakt toChange = new Kontakt("Tomasz", "Trzeci", "112");
        toChange.setNr(3L);
        zb.aktualizujKontakt(toChange);
        for(Kontakt k:zb.dajWszystkie()) {
            Log.d("DB", k.toString());
        }

        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}