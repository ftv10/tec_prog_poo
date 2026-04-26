public class Estudiante {
    // Atributos de instancia (privados - encapsulamiento)
    private int codigo;
    private String nombre;
    private double nota;


    // Variable STATIC: compartida por todos los objetos
    private static int totalEstudiantes = 0;

    // Constructor
    public Estudiante(){

    }

    public Estudiante(int _codigo, String _nombre, double _nota) {
        setCodigo(_codigo);
        setNombre(_nombre);
        setNota(_nota);
        totalEstudiantes++;
    }
    // getter an setter
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public int getCodigo() {
        return codigo;
    }
    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }
    public double getNota() {
        return nota;
    }
    public void setNota(double nota) {
        this.nota = nota;
    }
    // Método static
    public static int getTotalEstudiantes() { return totalEstudiantes; }

    //Metodos
    public void mostrarInfo() {
        System.out.println("Estudiante: " + nombre + " | Nota: " + nota);
    }

}