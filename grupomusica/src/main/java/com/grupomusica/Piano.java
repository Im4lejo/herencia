package com.grupomusica;

public class Piano implements Instrumento {
    @Override
    public void tocar (){
        System.out.println("tocar piano");
    }
    @Override
    public void melodia (){
        System.out.println("melodia de piano");
    }
}
