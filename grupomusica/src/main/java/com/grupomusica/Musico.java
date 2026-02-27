package com.grupomusica;

 public class Musico {
    protected Instrumento instrumento;
    public Musico (Instrumento instrumento){
        this.instrumento = instrumento;
    }
    public void interpretar(Instrumento instrumento){
        instrumento.tocar();
        instrumento.melodia();
    }
}
