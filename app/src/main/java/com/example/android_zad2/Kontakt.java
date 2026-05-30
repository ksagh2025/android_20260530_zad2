package com.example.android_zad2;

import androidx.annotation.NonNull;

public class Kontakt {

    private Long nr;
    private String imie;
    private String nazwisko;
    private String telefon;

    public Kontakt(){
        this.imie = "";
        this.nazwisko = "";
        this.telefon = "";
    }

    public Kontakt(String imie, String nazwisko, String telefon){
        this.imie = imie;
        this.nazwisko = nazwisko;
        this.telefon = telefon;
    }


    @NonNull
    public String toString(){
        return nr + "  " + imie + " " + nazwisko + " " + telefon;
    }

    public Long getNr() {
        return nr;
    }
    public void setNr(Long nr) {
        this.nr = nr;
    }
    public String getImie() {
        return imie;
    }
    public void setImie(String imie) {
        this.imie = imie;
    }
    public String getNazwisko() {
        return nazwisko;
    }
    public void setNazwisko(String nazwisko) {
        this.nazwisko = nazwisko;
    }
    public String getTelefon() {
        return telefon;
    }
    public void setTelefon(String telefon) {
        this.telefon = telefon;
    }



}
