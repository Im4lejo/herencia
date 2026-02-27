package com.salario;

public class Gerente extends Empleado {
    private int bono;
    public Gerente (int bono,String nombre, double salario){
        super(nombre, salario);
        this.bono = bono;
    }
    @Override
    public double calcularSalario(){
        
        return getSalario() + bono;
    }
}
