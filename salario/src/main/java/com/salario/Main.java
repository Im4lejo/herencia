package com.salario;

public class Main {
    public static void main(String[] args) {
        Empleado persona1 = new Gerente(100000, "luisardo", 2000000);
        System.out.println(persona1.calcularSalario());
    }
}