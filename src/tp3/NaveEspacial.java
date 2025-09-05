/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp3;

/**
 *
 * @author elune
 */
public class NaveEspacial {
    String nombre;
    int combustible;
    boolean enVuelo;
    
    public boolean despegar() {
        if (!enVuelo && combustible > 0) {
            enVuelo = true;
            System.out.println("La nave ha despegado.");
        } else if (combustible <= 0) {
            System.out.println("No hay combustible suficiente para despegar.");
        } else {
            System.out.println("La nave ya está en vuelo.");
        }
        return enVuelo;
    }
    public boolean aterrizar(){
        if(enVuelo = true){
            enVuelo = false;
            System.out.println("La nave a aterrizado");
        }
        else{
            System.out.println("La nave ya esta estacionada");
        }
        return enVuelo;
    }
    
     public void avanzar(int distanciaKm) {
        if (!enVuelo) {
            System.out.println("La nave no ha despegado.");
            return;
        }

        int combustibleNecesario = distanciaKm / 2;

        if (combustible >= combustibleNecesario) {
            combustible -= combustibleNecesario;
            System.out.println("La nave voló " + distanciaKm + " km. Combustible restante: " + combustible);
        } else {
            System.out.println("No hay suficiente combustible para recorrer " + distanciaKm + " km.");
        }
    }
     
     public void mostrarEstado(){
        System.out.println(nombre +" "+combustible+" "+enVuelo);
    }
    
    public int recargarCombustible(int litrosGasolina){
        if (litrosGasolina > 0){
        combustible += litrosGasolina;
            System.out.println("La nave a recargado " + litrosGasolina + " litros de gasolina");
        }
        return combustible;
    }
    
}
