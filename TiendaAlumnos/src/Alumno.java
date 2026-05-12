public class Alumno {

    // Atributos
    String matricula;
    String nombre;
    String carrera;
    double promedio;

    // Constructor
    public Alumno(String matricula, String nombre, String carrera, double promedio) {
        this.matricula = matricula;
        this.nombre = nombre;
        this.carrera = carrera;
        this.promedio = promedio;
    }

    public void mostrarFicha() {
        System.out.println("Matricula: " + matricula);
        System.out.println("Nombre: " + nombre);
        System.out.println("Carrera: " + carrera);
        System.out.println("Promedio: " + promedio);
    }

    public boolean estaAprobado() {
        return promedio >= 6;
    }

    public static void main(String[] args) {

        // Crear objetos
        Alumno alumno1 = new Alumno("202501", "Juan", "Sistemas", 8.5);
        Alumno alumno2 = new Alumno("202502", "Maria", "Industrial", 5.4);

        alumno1.mostrarFicha();

        if (alumno1.estaAprobado()) {
            System.out.println("Estado: Aprobado");
        } else {
            System.out.println("Estado: Reprobado");
        }

        System.out.println("-------------------");

        // Mostrar información alumno 2
        alumno2.mostrarFicha();

        if (alumno2.estaAprobado()) {
            System.out.println("Estado: Aprobado");
        } else {
            System.out.println("Estado: Reprobado");
        }
    }
}