import java.util.Scanner;

public class Desafio {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int opcion = 0;

        String nombre=" Mike Tyson";
        String tipoDeCuenta = "Corriente";
        double saldo= 1599.99;

        System.out.println("******************************");

        System.out.println("\n Nombre del Cliente: " +nombre);
        System.out.println(" El tipo de cuenta es: " +tipoDeCuenta);
        System.out.println(" Su saldo disponible es: " +saldo+ "$");
        System.out.println("\n******************************");

        String nemu = """
                *** Escoja una Opción ***
                1- Consultar Saldo.
                2- Retirar.
                3- Depositar.
                9- Salir
                """;


        while ( opcion !=9){
            System.out.println(nemu);
            opcion= leer.nextInt();

            switch (opcion){
                case 1:
                    System.out.println("El saldo actualizado es: " +saldo+ "$");
                break;
                case 2:
                    System.out.println("Ingrese el monto a returar");
                    double valorRetiarar = leer.nextDouble();
                        if (valorRetiarar > saldo){
                            System.out.println("Saldo insuficiente");
                        }else {
                            saldo = saldo - valorRetiarar;
                            System.out.println("Saldo actual es: " +saldo+ "$");
                        }

                break;
                case 3:
                    System.out.println("Ingrese el monto a Depositar");
                    double valorADepositar = leer.nextDouble();
                    saldo = saldo+valorADepositar;
                    System.out.println("Saldo actual es: " +saldo+ "$");
                break;
                case 9:
                    System.out.println("Saliendo del programa, gracias por utilizar nuetsros servicios");
                break;
                default:
                    System.out.println("Opción No valida");

            }


        }




    }
}
