public class EmpleadoContratista extends Empleado{
    private double tarifaPorProyecto;
    private double horasTrabajadas;

    public EmpleadoContratista(String nombre, double salario, double tarifaPorProyecto, double horasTrabajadas) {
        super(nombre, salario);
        this.tarifaPorProyecto = tarifaPorProyecto;
        this.horasTrabajadas = horasTrabajadas;
    }

    public double getTarifaPorProyecto() {
        return tarifaPorProyecto;
    }

    public void setTarifaPorProyecto(double tarifaPorProyecto) {
        this.tarifaPorProyecto = tarifaPorProyecto;
    }

    public double getHorasTrabajadas() {
        return horasTrabajadas;
    }

    public void setHorasTrabajadas(double horasTrabajadas) {
        this.horasTrabajadas = horasTrabajadas;
    }

    @Override
    public double calcularSalario() {
        return ((this.horasTrabajadas * getSalario() )+ this.tarifaPorProyecto);
    }

    public void imprimirEmpleado(){
        System.out.println("EMPLEADO [NOMBRE= "+getNombre()+", SALARIO= "+getSalario()+", TARIFAPROYECTO= "+tarifaPorProyecto+", HORASTRABAJADAS= "+horasTrabajadas);
    }
}
