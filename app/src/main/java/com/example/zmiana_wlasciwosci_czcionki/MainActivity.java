package com.example.zmiana_wlasciwosci_czcionki;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.w3c.dom.Text;

public class MainActivity extends AppCompatActivity {

    TextView rozmiar, tekst, stan;
    SeekBar suwak;
    Button przycisk;
    String[] wyraz = {"Dzień Dobry","Good Morning", "Buenos dias"};
    int domyslny = 20;
    int obecny_wyraz = 0;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);


        rozmiar = findViewById(R.id.rozmiar);
        tekst = findViewById(R.id.tekst);
        stan = findViewById(R.id.stan);
        suwak = findViewById(R.id.suwak);
        przycisk = findViewById(R.id.przycisk);
        suwak.setProgress(domyslny);
        tekst.setTextSize(domyslny);


        suwak.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener()
        {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                rozmiar.setText("Rozmiar: " + progress);
                domyslny = progress;
                tekst.setTextSize(progress);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });
        przycisk.setOnClickListener(v->{
            obecny_wyraz += 1;
            tekst.setText(wyraz[obecny_wyraz%3]);
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    public void zapisz(View view)
    {
        Toast.makeText(getApplicationContext(), "Stan zapisany pomyślnie ", Toast.LENGTH_SHORT).show();
    }
}