package com.example.dams10;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "Amanet")
public class Amanet2 {
    @PrimaryKey(autoGenerate = true)
    private int id;
    @ColumnInfo(name = "nume_administrator")
        private String nume_administrator;
        private String denumire;
        private String locatie;

        private int nr_obiecte;
        private float profit_luna_anterioara;

    public Amanet2(int id, String nume_administrator, String denumire, String locatie, int nr_obiecte, float profit_luna_anterioara) {
        this.id = id;
        this.nume_administrator = nume_administrator;
        this.denumire = denumire;
        this.locatie = locatie;

        this.nr_obiecte = nr_obiecte;
        this.profit_luna_anterioara = profit_luna_anterioara;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNume_administrator() {
        return nume_administrator;
    }

    public void setNume_administrator(String nume_administrator) {
        this.nume_administrator = nume_administrator;
    }

    public String getDenumire() {
        return denumire;
    }

    public void setDenumire(String denumire) {
        this.denumire = denumire;
    }

    public String getLocatie() {
        return locatie;
    }

    public void setLocatie(String locatie) {
        this.locatie = locatie;
    }



    public int getNr_obiecte() {
        return nr_obiecte;
    }

    public void setNr_obiecte(int nr_obiecte) {
        this.nr_obiecte = nr_obiecte;
    }

    public float getProfit_luna_anterioara() {
        return profit_luna_anterioara;
    }

    public void setProfit_luna_anterioara(float profit_luna_anterioara) {
        this.profit_luna_anterioara = profit_luna_anterioara;
    }

    @Override
    public String toString() {
        return "Amanet2{" +
                "id=" + id +
                ", nume_administrator='" + nume_administrator + '\'' +
                ", denumire='" + denumire + '\'' +
                ", locatie='" + locatie + '\'' +

                ", nr_obiecte=" + nr_obiecte +
                ", profit_luna_anterioara=" + profit_luna_anterioara +
                '}';
    }
}

