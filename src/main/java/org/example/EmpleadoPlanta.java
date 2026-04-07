package org.example;

public class EmpleadoPlanta extends Empleado {

    private String cargo;
    private int horaExtra;
    private double valorHoraExtra;
    private double auxilioTransporte;

    public EmpleadoPlanta(String nombre, String documento, int edad, double salario, TipoCategoriaEmpleado categoriaEmpleado, double descuentoSalud, double descuentoPension, String cargo, int horaExtra, double valorHoraExtra, double auxilioTransporte){

        super(nombre, documento, edad, salario, categoriaEmpleado, descuentoSalud, descuentoPension);
        this.cargo=cargo;
        this.valorHoraExtra=valorHoraExtra;
        this.auxilioTransporte=auxilioTransporte;
    }


    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public double getAuxilioTransporte() {
        return auxilioTransporte;
    }

    public void setAuxilioTransporte(double auxilioTransporte) {
        this.auxilioTransporte = auxilioTransporte;
    }

    public double getValorHoraExtra() {
        return valorHoraExtra;
    }

    public void setValorHoraExtra(double valorHoraExtra) {
        this.valorHoraExtra = valorHoraExtra;
    }

    public int getHoraExtra() {
        return horaExtra;
    }

    public void setHoraExtra(int horaExtra) {
        this.horaExtra = horaExtra;
    }
}