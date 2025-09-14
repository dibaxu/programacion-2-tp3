/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practico3;

/**
 *
 * @author Pedro
 */
public class NaveEspacial {    
    private String nombre;
    private double combustible;
    private final double CAPACIDAD_MAXIMA = 100.0;
    
    public NaveEspacial(String nombre, double combustible) {
        this.nombre = nombre;
        this.combustible = Math.min(combustible, CAPACIDAD_MAXIMA);
    }
    
    public void despegar() {
        if (combustible >= 10) {
            combustible -= 10;
            System.out.println(nombre + " ha despegado. Combustible restante: " + combustible);
        } else {
            System.out.println("No hay suficiente combustible.");
        }
    }
    
    public void avanzar(double distancia) {
        double combustibleNecesario = distancia * 0.5;
        
        if (combustible >= combustibleNecesario) {
            combustible -= combustibleNecesario;
            System.out.println(nombre + " avanzó " + distancia + " km. Combustible usado: " + 
                              combustibleNecesario + ", restante: " + combustible);
        } else {
            System.out.println("Combustible insuficiente.");
        }
    }
    
    public void recargarCombustible(double cantidad) {
        if (cantidad > 0) {
            double nuevoCombustible = combustible + cantidad;
            if (nuevoCombustible > CAPACIDAD_MAXIMA) {
                combustible = CAPACIDAD_MAXIMA;
                System.out.println("Combustible cargado. Tanque lleno: " + CAPACIDAD_MAXIMA);
            } else {
                combustible = nuevoCombustible;
                System.out.println("Combustible cargado. Total: " + combustible);
            }
        }
    }
    
    public void mostrarEstado() {
        System.out.println("Nave: " + nombre);
        System.out.println("Combustible: " + combustible + "/" + CAPACIDAD_MAXIMA);
    }
}
