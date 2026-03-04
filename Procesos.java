public class Procesos {

    public String generarResultado(Estudiante e) {

        double prom = e.calcularPromedio();

        if (prom >= 3.5) {
            return "El promedio es: " + prom + " - GANA la materia";
        } else {
            return "El promedio es: " + prom + " - PIERDE la materia";
        }
    }
}