package com.polimorfo;
import java.math.*;
public class Circulo extends Figura {
    private double pi = 3.14;
    private double radio;
    public Circulo ( double radio){
        this.radio = radio;
    }
    @Override
    public double calcularArea(){
        return this.pi * Math.pow(this.radio,2);
    }
}
