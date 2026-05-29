class Empleado {

    String nombre;
    private double salario;

    public Empleado(String nombre, double salario) {
        this.nombre = nombre;
        this.salario = salario;
    }

    public double getSalario() {
        return salario;
    }

    public double calcularSalarioAnual() {
        return getSalario() * 12;
    }

    public void mostrarInformacion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Salario mensual: " + salario);
        System.out.println("Salario anual: " + calcularSalarioAnual());
    }
}

    public class Main {

    public static void main(String[] args) {

        Empleado empleado1 = new Empleado("Juana", 3000);

        empleado1.mostrarInformacion();
    }
}