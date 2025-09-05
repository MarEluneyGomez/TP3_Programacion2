/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp3;

/**
 *
 * @author elune
 */
public class Gallina {
    int idGallina;
    int edad;
    int huevosPuestos;
    
    public void mostrarEstado(){
        System.out.println(idGallina +" "+edad+" "+huevosPuestos);
    }
    public int envejecer(int años){
        if(años > 0){
            edad += años;
        }
    return edad;
    }
    public int ponerHuevos(int huevos){
        if(huevos > 0){
            huevosPuestos += huevos;
        }
    return huevos;
    }
}
