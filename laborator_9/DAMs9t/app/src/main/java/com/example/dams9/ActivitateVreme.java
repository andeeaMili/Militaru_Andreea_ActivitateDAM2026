package com.example.dams9;

import android.os.Bundle;
import android.os.Looper;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class ActivitateVreme extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_activitate_vreme);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        EditText editTextOras = findViewById(R.id.editTextOras);
        Button buton = findViewById(R.id.button);
        TextView textView = findViewById(R.id.textView);
            Executor executor = Executors.newSingleThreadExecutor();
            Handler handler = new Handler(Looper.getMainLooper());
        buton.setOnClickListener(v -> {
            String oras = editTextOras.getText().toString();

            executor.execute(new Runnable() {

                @Override
                public void run() {

                    String apiKey="zpka_6286d439e75d4d7d9339f6dd9b370d45_44e06529";
                    String link = "https://dataservice.accuweather.com/locations/v1/cities/search?apikey="
                            + apiKey + "&q=" + oras;
                    try {
                        URL url=new URL(link);
                        HttpURLConnection conn=(HttpURLConnection) url.openConnection();
                        BufferedReader reader=new BufferedReader(new InputStreamReader(conn.getInputStream()));
                        StringBuilder builder=new StringBuilder("");
                        String linie;
                        while ((linie = reader.readLine()) != null) {
                            builder.append(linie);
                        }
                        reader.close();
                        //pasrasre fiesier jsonn
                        JSONArray vector=new JSONArray(builder.toString());
                        JSONObject obiect=vector.getJSONObject(0);
                        String cheieOras=obiect.getString("Key");
                        handler.post(() -> {
                            textView.setText(cheieOras);
                        });
                    //partea 2 parsare rezultat
                        String linkVreme = "https://dataservice.accuweather.com/forecasts/v1/daily/1day/"
                                + cheieOras + "?apikey=" + apiKey + "&metric=true";
                        URL urlVreme=new URL(linkVreme);
                        HttpURLConnection connVreme = (HttpURLConnection) urlVreme.openConnection();
                        BufferedReader readerVreme=new BufferedReader(new InputStreamReader(connVreme.getInputStream()));
                        StringBuilder builderVreme=new StringBuilder("");
                        String linieVreme;
                        while ((linieVreme = readerVreme.readLine()) != null) {
                            builderVreme.append(linieVreme);
                        }
                        readerVreme.close();
                        JSONObject rezultat = new JSONObject(builderVreme.toString());
                        JSONArray prognoze = rezultat.getJSONArray("DailyForecasts");
                        JSONObject zi = prognoze.getJSONObject(0);
                        JSONObject temperatura = zi.getJSONObject("Temperature");

                        JSONObject minim = temperatura.getJSONObject("Minimum");
                        JSONObject maxim = temperatura.getJSONObject("Maximum");

                        double tempMin = minim.getDouble("Value");
                        double tempMax = maxim.getDouble("Value");

                        handler.post(() -> {
                            textView.setText("Cheie oras: " + cheieOras
                                    + "\nTemperatura minima: " + tempMin + " °C"
                                    + "\nTemperatura maxima: " + tempMax + " °C");
                        });
                    } catch (Exception e) {
                            throw new RuntimeException(e);
                    }

                }
            });
        });
    }

}