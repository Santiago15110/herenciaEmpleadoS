package org.example;

public class Empleado {

    protected String nombre;
    protected String documento;
    protected int edad;
    protected double salario;
    protected TipoCategoriaEmpleado categoriaEmpleado;
    protected double descuentoSalud;
    protected double descuentoPension;

    public Empleado(String nombre, String documento, int edad, double salario, TipoCategoriaEmpleado categoriaEmpleado, double descuentoSalud, double descuentoPension) {

        this.nombre = nombre;
        this.documento = documento;
        this.edad = edad;
        this.salario = salario;
        this.categoriaEmpleado = categoriaEmpleado;
        this.descuentoSalud = descuentoSalud;
        this.descuentoPension = descuentoPension;
    }





    public double calcularSalarioBruto(String documento){


        for()
    }


    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public double getDescuentoSalud() {
        return descuentoSalud;
    }

    public void setDescuentoSalud(double descuentoSalud) {
        this.descuentoSalud = descuentoSalud;
    }

    public TipoCategoriaEmpleado getCategoriaEmpleado() {
        return categoriaEmpleado;
    }

    public void setCategoriaEmpleado(TipoCategoriaEmpleado categoriaEmpleado) {
        this.categoriaEmpleado = categoriaEmpleado;
    }

    public double getDescuentoPension() {
        return descuentoPension;
    }

    public void setDescuentoPension(double descuentoPension) {
        this.descuentoPension = descuentoPension;
    }
}
