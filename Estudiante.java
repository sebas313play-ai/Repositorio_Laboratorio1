public class Estudiante {

    private String documento;
    private String nombre;
    private String materia;
    private double nota1;
    private double nota2;
    private double nota3;
    private double promedio;

    public Estudiante(String documento, String nombre, String materia,
                      double nota1, double nota2, double nota3) {
        this.documento = documento;
        this.nombre = nombre;
        this.materia = materia;
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.nota3 = nota3;
    }

    public double calcularPromedio() {
        promedio = (nota1 + nota2 + nota3) / 3;
        return promedio;
    }

    public String getDocumento() { return documento; }
    public String getNombre() { return nombre; }
    public String getMateria() { return materia; }
    public double getNota1() { return nota1; }
    public double getNota2() { return nota2; }
    public double getNota3() { return nota3; }
    public double getPromedio() { return promedio; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setMateria(String materia) { this.materia = materia; }
    public void setNota1(double nota1) { this.nota1 = nota1; }
    public void setNota2(double nota2) { this.nota2 = nota2; }
    public void setNota3(double nota3) { this.nota3 = nota3; }
}
