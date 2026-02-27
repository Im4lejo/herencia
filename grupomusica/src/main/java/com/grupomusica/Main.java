package com.grupomusica;

public class Main {
    public static void main(String[] args) {
        Instrumento piano = new Piano();
        Instrumento trompeta = new Trompeta();
        Musico musico1 = new Musico(piano);   
        Musico musico2 = new Musico(trompeta); 
        musico1.interpretar(piano);
        musico2.interpretar(trompeta);
    }
}