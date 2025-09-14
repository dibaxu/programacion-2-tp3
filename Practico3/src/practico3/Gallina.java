/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practico3;

/**
 *
 * @author Pedro
 */
public class Gallina {    
    private String idGallina;
    private int edad;
    private int huevosPuestos;
    
    public Gallina(String idGallina, int edad) {
        this.idGallina = idGallina;
        this.edad = edad;
        this.huevosPuestos = 0;
    }
    
    public void ponerHuevo() {
        if (edad >= 1) {
            huevosPuestos++;
            System.out.println(idGallina + " puso un huevo. Total: " + huevosPuestos);
        } else {
            System.out.println(idGallina + " todavía no puso huevos.");
        }
    }
    
    public void envejecer() {
        edad++;
        System.out.println(idGallina + " cumplió " + edad + " meses");
    }
    
    public void mostrarEstado() {
        System.out.println("Gallina ID: " + idGallina);
        System.out.println("Edad: " + edad + " meses");
        System.out.println("Huevos puestos: " + huevosPuestos);
    }
}
