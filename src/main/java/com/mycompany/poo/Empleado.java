package com.mycompany.poo;

public class Empleado {
    
    private int id;
    private String nombre;
    private String puesto;
    private double salario;
    
    private static int totalEmpleados = 0;
    
    private static int siguienteId = 1;
    
    public Empleado(int id, String nombre, String puesto, double salario) {
        this.id = id;
        this.nombre = nombre;
        this.puesto = puesto;
        this.salario = salario;
        totalEmpleados++;
    }
    
    public Empleado(String nombre, String puesto) {
        this.id = siguienteId++;
        this.nombre = nombre;
        this.puesto = puesto;
        this.salario = 0.0;
        totalEmpleados++;
    }
    
    public void actualizarSalario(double porcentaje) {
        this.salario = this.salario * (1 + porcentaje / 100.0);
    }
    
    public void actualizarSalario(int cantidad) {
        this.salario = this.salario + cantidad;
    }
    
    public static int mostrarTotalEmpleados() {
        return totalEmpleados;
    }
    
    @Override
    public String toString() {
        return String.format("Empleado{id=%d, nombre='%s', puesto='%s', salario=%.2f}", 
                id, nombre, puesto, salario);
    }
    
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getPuesto() {
        return puesto;
    }
    
    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }
    
    public double getSalario() {
        return salario;
    }
    
    public void setSalario(double salario) {
        this.salario = salario;
    }
}
