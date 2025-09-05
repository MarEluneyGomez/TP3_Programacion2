package tp3;

public class Estudiante {
    String nombre;
    String apellido;
    String curso;
    double calificacion;
    
    public void mostrarInfo() {
        System.out.println(nombre + " " + apellido + " " + curso + " " + calificacion);
    }

    public double subirCalificacion(double nota) {
        if (nota >= 0 && nota <= 10) {
            calificacion += nota;
        } else {
            System.out.println("La nota ingresada no es válida");
        }
        return calificacion;
    }

    public double bajarCalificacion(double nota) {
        if (nota >= 0 && nota <= 10) {
            calificacion -= nota;
        } else {
            System.out.println("La nota ingresada no es válida");
        }
        return calificacion;
    }
}




