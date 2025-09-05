/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tp3;

/**
 *
 * @author elune
 */
public class TP3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        //PREGUNTA 1
        Estudiante est1 = new Estudiante();
        
        est1.nombre = "Juan";
        est1.apellido = "Pérez";
        est1.curso = "Progamación";
        est1.calificacion = 7.5;

        est1.mostrarInfo();

        est1.subirCalificacion(1.5);
        System.out.println("Después de subir: " + est1.calificacion);

        est1.bajarCalificacion(2);
        System.out.println("Después de bajar: " + est1.calificacion);

        est1.mostrarInfo();
        
        //PREGUNTA 2
        
        Mascota masc1 = new Mascota();
        
        masc1.nombre = "Negrito";
        masc1.especie = "Perro";
        masc1.edad = 2;
        
        masc1.mostrarInfo();
        
        masc1.cumplirAnios(true);
        
        masc1.mostrarInfo();
        //PREGUNTA 2
        
        Libro lib1 = new Libro();
        
        lib1.autor = "Brandon Sanderson";
        lib1.libro = "Nacidos de la bruma";
        
        lib1.setAñoPublicacion(-10);
        
        lib1.setAñoPublicacion(2006);
    
        lib1.getAñoPublicacion();
        
        //PREGUNTA 4
        
        Gallina gall1 = new Gallina();
        Gallina gall2 = new Gallina();
        
        gall1.idGallina = 1;
        gall2.idGallina = 2;
        
        gall1.edad = 2;
        gall2.edad = 5;
        
        gall1.huevosPuestos = 0;
        gall2.huevosPuestos = 30;
        
        gall1.mostrarEstado();
        gall2.mostrarEstado();
        
        gall1.envejecer(2);
        gall2.envejecer(2);
        
        gall1.ponerHuevos(60);
        gall2.ponerHuevos(65);
        
        gall1.mostrarEstado();
        gall2.mostrarEstado();
        
        //PREGUNTA 5
        
        NaveEspacial nav1 = new NaveEspacial();
        
        nav1.nombre = "Estellaris";
        nav1.combustible = 50;

        nav1.mostrarEstado();
        
        nav1.despegar();
        nav1.avanzar(150);
        
        nav1.aterrizar();
        nav1.recargarCombustible(25);
        nav1.despegar();
        nav1.avanzar(150);
    }
    
}
