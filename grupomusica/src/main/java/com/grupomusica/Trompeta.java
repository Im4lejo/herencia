package com.grupomusica;

public class Trompeta implements Instrumento {
    @Override
    public void tocar (){
        System.out.println("tocar  trompeta");
    }
    @Override
    public void melodia (){
        System.out.println("melodia de la trompeta");
    }
}
