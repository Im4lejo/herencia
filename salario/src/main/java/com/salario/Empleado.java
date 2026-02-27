package com.salario;

abstract public class Empleado {
    private String nombre;
    private double salario;
    public Empleado (String nombre, double salario){
        this.nombre = nombre;
        this.salario = salario;
    }
    public double getSalario(){
        return salario;
    }
    public double setSalario(double salario){
        this.salario = salario;
        return salario;
    }
    abstract public double calcularSalario();
}
