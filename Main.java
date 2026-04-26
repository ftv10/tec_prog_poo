public class Main {
    public static void main(String[] args) {
        Estudiante e1 = new Estudiante(1001, "Ana Garcia", 16.5);
        Estudiante e2 = new Estudiante(1002, "Luis Torres", 14);
        Estudiante e3 = new Estudiante(1003, "Rosa Diaz", 18);

        e1.mostrarInfo();
        e2.mostrarInfo();
        e3.mostrarInfo();

        System.out.println("Total estudiantes: " + Estudiante.getTotalEstudiantes());
    }
}
