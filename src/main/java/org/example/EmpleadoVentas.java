package org.example;

public class EmpleadoVentas extends Empleado{

    private double totalVentas;
    private double porcentajeComision;

    public EmpleadoVentas(String nombre, String documento, int edad, double salario, TipoCategoriaEmpleado categoriaEmpleado, double descuentoSalud, double descuentoPension, double totalVentas, double porcentajeComision){
        super(nombre, documento, edad, salario, categoriaEmpleado, descuentoSalud, descuentoPension);
        this.totalVentas=totalVentas;
        this.porcentajeComision=porcentajeComision;
    }


    public boolean registrarEmpleadoPlanta(String nombre, String documento, int edad, double salario, TipoCategoriaEmpleado categoriaEmpleado, double descuentoSalud, double

                                           )


    public double getTotalVentas() {
        return totalVentas;
    }

    public void setTotalVentas(double totalVentas) {
        this.totalVentas = totalVentas;
    }

    public double getPorcentajeComision() {
        return porcentajeComision;
    }

    public void setPorcentajeComision(double porcentajeComision) {
        this.porcentajeComision = porcentajeComision;
    }
}
