/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp3;

/**
 *
 * @author elune
 */
public class Mascota {
    String nombre;
    String especie;
    int edad;
    
    public void mostrarInfo(){
        System.out.println(nombre +" "+especie+" "+edad);
    }    
    public int cumplirAnios(boolean cumpleAnios){
        if (cumpleAnios = true){
            edad+= 1;
        }
    return edad;
    }
}
