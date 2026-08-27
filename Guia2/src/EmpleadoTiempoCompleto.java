public class EmpleadoTiempoCompleto extends Empleado {
    public EmpleadoTiempoCompleto(String nombre, double salario) {
        super(nombre, salario);
    }

    @Override
    public double calcularSalario() {
        return getSalario();
    }

    public String imprimirEmpleado(){
        return "EMPLEADO [NOMBRE= "+getNombre()+", SALARIO= "+getSalario()+ "]";
    }
}
