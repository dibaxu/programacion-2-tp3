/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practico3;

/**
 *
 * @author Pedro
 */
public class Practico3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {        
        Estudiante estudiante1 = new Estudiante("Juan", "García", "Programacion", 85.5);
        
        estudiante1.mostrarInfo();
        estudiante1.subirCalificacion(10);
        estudiante1.bajarCalificacion(5);
        estudiante1.mostrarInfo();
        
        Mascota mascota1 = new Mascota("Pepe", "Gato", 3);
        
        mascota1.mostrarInfo();
        mascota1.cumplirAnios();
        mascota1.cumplirAnios();
        mascota1.mostrarInfo();
        
        Libro libro1 = new Libro("Bajar es lo peor", "Mariana Enriquez", 1995);        
        libro1.mostrarInfo();
        libro1.setAñoPublicacion(-100);
        libro1.setAñoPublicacion(2020);        
        libro1.mostrarInfo();
        
        Gallina gallina1 = new Gallina("Galli001", 3);
        Gallina gallina2 = new Gallina("Galli002", 0);
        gallina1.mostrarEstado();
        gallina2.mostrarEstado();
        gallina1.ponerHuevo();
        gallina2.ponerHuevo();
        gallina1.envejecer();
        gallina2.envejecer();
        gallina2.envejecer();
        gallina2.ponerHuevo();
        gallina1.mostrarEstado();
        gallina2.mostrarEstado();
        
        NaveEspacial nave1 = new NaveEspacial("Arsat-1", 50);        
        nave1.mostrarEstado();
        nave1.avanzar(100);
        nave1.avanzar(10);
        nave1.recargarCombustible(40);
        nave1.avanzar(50);
        nave1.despegar();        
        nave1.mostrarEstado();
    }
    
}
