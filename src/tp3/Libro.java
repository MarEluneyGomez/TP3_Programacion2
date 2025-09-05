/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp3;

/**
 *
 * @author elune
 */
public class Libro {
   String libro;
   String autor;
   private int añoPublicacion;

    public String getLibro() {
        return libro;
    }

    public String getAutor() {
        return autor;
    }

    public int getAñoPublicacion() {
        return añoPublicacion;
    }

    public void setAñoPublicacion(int añoPublicacion) {
        if(añoPublicacion > 0 || añoPublicacion < 2026){
        this.añoPublicacion = añoPublicacion;}
        else{
            System.out.println("Año de publicacion invalido");
        }
    }
   
   
   
}
