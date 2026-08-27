public class EmpleadoPorHoras extends Empleado{
   private double horasTrabajadas;

    public EmpleadoPorHoras(String nombre, double salario, double horasTrabajadas) {
        super(nombre, salario);
        this.horasTrabajadas = horasTrabajadas;
    }

    @Override
    public double calcularSalario() {
        return getSalario() * this.horasTrabajadas;
    }
    public void imprimirEmpleado(){
        System.out.println("EMPLEADO [NOMBRE= "+getNombre()+", SALARIO= "+getSalario()+", HORASTRABAJADAS= "+horasTrabajadas);
    }

}
