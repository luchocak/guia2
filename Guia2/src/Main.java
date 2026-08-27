import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scn = new Scanner(System.in);

        ///EJERCICIO 1

        Empleado h1 = new EmpleadoPorHoras("sdfasdfag",5000.0,80);
        Empleado ct1 = new EmpleadoContratista("#sadadfadfasfd",5000.0, 15000.0, 100);


        System.out.println("CONTRATAR NUEVO EMPLEADO:");

        do{
            System.out.println("1. TIEMPO COMPLETO");
            System.out.println("2. POR HORAS");
            System.out.println("3. POR CONTRATISTA");

            int opc = scn.nextInt();

            switch (opc){
                case 1:
                    System.out.println("NOMBRE:");
                    String nombre = scn.nextLine();
                    System.out.println("SALARIO:");
                    double salario = scn.nextDouble();
                    Empleado c1 = new EmpleadoTiempoCompleto(nombre,salario);
                    System.out.println("EMPLEADO CARGADO");
                    System.out.println(c1);
                    break;
            }
        }
    }
}
