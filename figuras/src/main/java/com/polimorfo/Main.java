package com.polimorfo;

public class Main {
    public static void main(String[] args) {
        Figura areaCirculo = new Circulo(2);
        Figura areaTriangulo = new Triangulo(2,3);
        Figura areaCuadrado = new Cuadrado(2);
        System.out.println(areaCirculo.calcularArea());
        System.out.println(areaTriangulo.calcularArea());
        System.out.println(areaCuadrado.calcularArea());
    }
}