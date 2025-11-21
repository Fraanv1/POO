package com.mycompany.poo;

public class POO {

    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE GESTIÓN DE EMPLEADOS ===\n");
        
        System.out.println("1. Creando empleados con constructor completo:");
        Empleado empleado1 = new Empleado(1, "Juan Pérez", "Desarrollador", 50000.0);
        Empleado empleado2 = new Empleado(2, "María García", "Gerente", 80000.0);
        System.out.println(empleado1.toString());
        System.out.println(empleado2.toString());
        System.out.println();
        
        System.out.println("2. Creando empleados con constructor simplificado:");
        Empleado empleado3 = new Empleado("Carlos López", "Analista");
        Empleado empleado4 = new Empleado("Ana Martínez", "Diseñadora");
        System.out.println(empleado3.toString());
        System.out.println(empleado4.toString());
        System.out.println();
        
        System.out.println("3. Actualizando salarios por porcentaje:");
        System.out.println("Antes: " + empleado1.toString());
        empleado1.actualizarSalario(15.0);
        System.out.println("Después (15% aumento): " + empleado1.toString());
        System.out.println();
        
        System.out.println("Antes: " + empleado2.toString());
        empleado2.actualizarSalario(10.0);
        System.out.println("Después (10% aumento): " + empleado2.toString());
        System.out.println();
        
        System.out.println("4. Actualizando salarios por cantidad fija:");
        System.out.println("Antes: " + empleado3.toString());
        empleado3.setSalario(45000.0);
        empleado3.actualizarSalario(5000);
        System.out.println("Después (aumento fijo de 5000): " + empleado3.toString());
        System.out.println();
        
        System.out.println("Antes: " + empleado4.toString());
        empleado4.setSalario(40000.0);
        empleado4.actualizarSalario(3000);
        System.out.println("Después (aumento fijo de 3000): " + empleado4.toString());
        System.out.println();
        
        System.out.println("5. Información final de todos los empleados:");
        System.out.println(empleado1.toString());
        System.out.println(empleado2.toString());
        System.out.println(empleado3.toString());
        System.out.println(empleado4.toString());
        System.out.println();
        
        System.out.println("6. Total de empleados creados:");
        System.out.println("Total: " + Empleado.mostrarTotalEmpleados() + " empleados");
        System.out.println();
        
        System.out.println("7. Demostración de encapsulamiento (getters y setters):");
        System.out.println("Nombre del empleado 1: " + empleado1.getNombre());
        System.out.println("Puesto del empleado 2: " + empleado2.getPuesto());
        System.out.println("Salario del empleado 3: " + empleado3.getSalario());
        
        empleado1.setPuesto("Desarrollador Senior");
        System.out.println("Puesto actualizado del empleado 1: " + empleado1.getPuesto());
        System.out.println();
        
        System.out.println("=== FIN DEL SISTEMA ===");
    }
}
