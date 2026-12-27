package ejercicioaerolinea;

import java.util.Scanner;

public class EjercicioAerolinea {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // crear matriz 
        int vuelos[][] = new int[6][3];

        //cargamos la matriz
        for (int f = 0; f < 6; f++) {
            for (int c = 0; c < 3; c++) {
                System.out.println("Ingrese la cantidad de asientos para el destino: " + f + " Horario: " + c);
                vuelos[f][c] = teclado.nextInt();
            }
        }

        //ventas de asientos
        Scanner teclado2 = new Scanner(System.in);
        String bandera = "";
        int destino, horario, asiento;
        while (!bandera.equalsIgnoreCase("finish")) {
            System.out.println("Ingrese el N° de destino: ");
            destino = teclado.nextInt();
            System.out.println("Ingrese el horario de horario: ");
            horario = teclado.nextInt();
            {
                System.out.println("Ingrese el asiento del vuelo ");
                asiento = teclado.nextInt();

                if (destino >= 0 && destino <= 5) {
                    if (horario >= 0 && horario <= 2) {
                        if (vuelos[destino][horario] >= asiento) {
                            System.out.println("Tu reserva fue realizada con EXITO");
                            vuelos[destino][horario] = vuelos[destino][horario] - asiento;
                        } else {
                            System.out.println("No hay asinetos disponibles");
                        }

                    } else {
                        System.out.println("Horario no existe. Ingrese un horaerio entre 0 y 2");
                    }
                } else {
                    System.out.println("");
                }

                System.out.println("¿Desea seguir reservando?, SI No escriba Finish para salir"
                        + "De lo contrario escriba Continuar");
                bandera = teclado2.nextLine();
            }

        }

    }

}
