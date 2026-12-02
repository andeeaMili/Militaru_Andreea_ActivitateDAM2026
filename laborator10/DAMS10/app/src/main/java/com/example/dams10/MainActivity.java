package com.example.dams10;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.room.Room;

import java.util.List;

public class MainActivity extends AppCompatActivity {
    private static AmanetDatabase database;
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
                "AmanetDatabase").allowMainThreadQueries().build();
    }
    //cerinta2
    public void selectMethod(View view) {
        List<Amanet2> amanet2 =
                database.amanetDAO().getAllAmanet();

        ListView listView = findViewById(R.id.listView);

        ArrayAdapter<Amanet2> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                amanet2
        );

        listView.setAdapter(adapter);
    }
    //cerinta 1
    public void insertMethod(View view) {
       // Amanet2 amanet = new Amanet2(10, "Andreea", "GOLD", "Bucuresti", 7, 10000);

        EditText id=findViewById(R.id.etID);
        EditText denumire=findViewById(R.id.etDenumire);
        EditText administrator=findViewById(R.id.etAdministrator);
        EditText locatie=findViewById(R.id.etLocatie);
        EditText profit=findViewById(R.id.etProfit);
        EditText nro=findViewById(R.id.etNrObiecte);
        try{

            int idF=Integer.parseInt(id.getText().toString());
            String administratorF=administrator.getText().toString();
            String denumireF=denumire.getText().toString();
            String locatieF=locatie.getText().toString();
            int nrF=Integer.parseInt(nro.getText().toString());
            float profitF=Float.parseFloat(profit.getText().toString());
            Amanet2 amanet= Amanet2(idF,administratorF,denumireF,locatieF,nrF, profitF);
            database.amanetDAO().insertAmanet(amanet);
        }
        catch(Exception e){

        }


        Toast.makeText(this, "Inserare cu succes!",
                Toast.LENGTH_SHORT).show();
    }
    }
