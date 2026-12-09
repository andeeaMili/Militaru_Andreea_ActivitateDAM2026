package com.example.dams10;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.room.Room;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class MainActivity extends AppCompatActivity {

    private static AmanetDatabase database;
    private Amanet2 amanetSelectat;

    private EditText id, denumire, administrator, locatie, profit, nro;
    private ListView listView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        database = Room.databaseBuilder(
                        this,
                        AmanetDatabase.class,
                        "AmanetDatabase")
                .allowMainThreadQueries()
                .build();

        id = findViewById(R.id.etID);
        denumire = findViewById(R.id.etDenumire);
        administrator = findViewById(R.id.etAdministrator);
        locatie = findViewById(R.id.etLocatie);
        profit = findViewById(R.id.etProfit);
        nro = findViewById(R.id.etNrObiecte);
        listView = findViewById(R.id.listView);

        listView.setOnItemClickListener((parent, view, position, itemId) -> {

            amanetSelectat = (Amanet2) parent.getItemAtPosition(position);

            id.setText(String.valueOf(amanetSelectat.getId()));
            administrator.setText(amanetSelectat.getNume_administrator());
            denumire.setText(amanetSelectat.getDenumire());
            locatie.setText(amanetSelectat.getLocatie());
            nro.setText(String.valueOf(amanetSelectat.getNr_obiecte()));
            profit.setText(String.valueOf(amanetSelectat.getProfit_luna_anterioara()));

            //bonus
            EditText editLocatie = new EditText(this);
            editLocatie.setText(amanetSelectat.getLocatie());

            new AlertDialog.Builder(this)
                    .setTitle("Modificare locatie")
                    .setView(editLocatie)
                    .setPositiveButton("Salvare", (dialog, which) -> {

                        amanetSelectat.setLocatie(
                                editLocatie.getText().toString());

                        database.amanetDAO().update(amanetSelectat);

                        locatie.setText(editLocatie.getText().toString());

                        selectMethod(null);

                        Toast.makeText(this, "Modificare cu succes!",
                                Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton("Anulare", null)
                    .show();
        });
        //ex4 LAB11
        listView.setOnItemLongClickListener((parent, view, position, itemId) -> {

            Amanet2 amanet = (Amanet2) parent.getItemAtPosition(position);

            salveazaPreferinte(amanet);

            Toast.makeText(this, "Adaugat la favorite!",
                    Toast.LENGTH_SHORT).show();

            return true;
        });
        selectMethod(null);
    }

    //cerinta 1
    public void insertMethod(View view) {
        try {
            int idF = Integer.parseInt(id.getText().toString());
            String administratorF = administrator.getText().toString();
            String denumireF = denumire.getText().toString();
            String locatieF = locatie.getText().toString();
            int nrF = Integer.parseInt(nro.getText().toString());
            float profitF = Float.parseFloat(profit.getText().toString());

            Amanet2 amanet = new Amanet2(
                    idF, administratorF, denumireF, locatieF, nrF, profitF);
                //LAB11
            database.amanetDAO().insertAmanet(amanet);
            salveazaInFisier(amanet);

            Toast.makeText(this, "Inserare cu succes!",
                    Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(this, "Date invalide sau ID existent!",
                    Toast.LENGTH_SHORT).show();
        }
    }

    //cerinta 2
    public void selectMethod(View view) {

        amanetSelectat = null;

        List<Amanet2> amanet2 =
                database.amanetDAO().getAllAmanet();

        ArrayAdapter<Amanet2> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                amanet2
        );

        listView.setAdapter(adapter);
    }

    //cerinta 3
    public void selectById(View view) {

        try {
            int idF = Integer.parseInt(id.getText().toString());

            Amanet2 amanet = database.amanetDAO().getById(idF);

            amanetSelectat = null;

            ArrayAdapter<Amanet2> adapter = new ArrayAdapter<>(
                    this,
                    android.R.layout.simple_list_item_1
            );

            if (amanet != null) {
                adapter.add(amanet);
            } else {
                Toast.makeText(this, "Amanet inexistent!",
                        Toast.LENGTH_SHORT).show();
            }

            listView.setAdapter(adapter);

        } catch (Exception e) {
            Toast.makeText(this, "Introduceti un ID valid!",
                    Toast.LENGTH_SHORT).show();
        }
    }

    //cerinta 4 - stergere
    public void deleteMethod(View view) {

        if (amanetSelectat != null) {

            database.amanetDAO().delete(amanetSelectat);

            selectMethod(view);

            Toast.makeText(this, "Stergere cu succes!",
                    Toast.LENGTH_SHORT).show();

        } else {
            Toast.makeText(this, "Selectati un amanet din lista!",
                    Toast.LENGTH_SHORT).show();
        }
    }

    //cerinta 4 - modificare
    public void updateMethod(View view) {

        if (amanetSelectat != null) {

            try {
                Amanet2 amanet = new Amanet2(
                        amanetSelectat.getId(),
                        administrator.getText().toString(),
                        denumire.getText().toString(),
                        locatie.getText().toString(),
                        Integer.parseInt(nro.getText().toString()),
                        Float.parseFloat(profit.getText().toString())
                );

                database.amanetDAO().update(amanet);

                selectMethod(view);

                Toast.makeText(this, "Modificare cu succes!",
                        Toast.LENGTH_SHORT).show();

            } catch (Exception e) {
                Toast.makeText(this, "Date invalide!",
                        Toast.LENGTH_SHORT).show();
            }

        } else {
            Toast.makeText(this, "Selectati un amanet din lista!",
                    Toast.LENGTH_SHORT).show();
        }
    }

    //cerinta 4 - numarare
    public void countMethod(View view) {

        int nr = database.amanetDAO().count();

        Toast.makeText(this, "Numar amaneturi: " + nr,
                Toast.LENGTH_SHORT).show();
    }

    //cerinta 2 LAB11
    public void salveazaInFisier(Amanet2 amanet) {
        try {
            FileOutputStream fos;
            fos = openFileOutput("fisier", MODE_APPEND);
            fos.write((amanet.toString() + "\n").getBytes());
            fos.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    //cerinta 4 LAB11
    public void salveazaPreferinte(Amanet2 amanet) {
        SharedPreferences sp;
        sp = getSharedPreferences("sharedPref", MODE_PRIVATE);
        //ex 5
        Set<String> favorite = new HashSet<>(
                sp.getStringSet("favorite", new HashSet<>()));
            //facem colectie ca sa salvam mai multe
        favorite.add(amanet.toString());
       //5
        //putem sa modificam preferintele cu edit pentru a le salva
        SharedPreferences.Editor editor = sp.edit();
        editor.putStringSet("favorite", favorite);
        editor.commit();
    }
    //cerinta 5.2 LAB11
    public void veziPreferinte(View view) {
        Intent it = new Intent(this, ActivitateFavorite.class);
        startActivity(it);
    }

    //cerinta 6 LAB11
    public void deschideSetari(View view) {
        Intent it = new Intent(this, ActivitateSetari.class);
        startActivity(it);
    }
}