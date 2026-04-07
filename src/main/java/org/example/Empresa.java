package org.example;

import java.util.ArrayList;

public class Empresa {

    private String nombre;
    private String direccion;
    private ArrayList<Empleado> listEmpleados;

    public Empresa(String nombre, String direccion){
        this.nombre=nombre;
        this.direccion=direccion;
        listEmpleados = new ArrayList<>();
    }
}
