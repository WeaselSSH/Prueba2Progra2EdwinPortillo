package prueba2parcial2;

import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Prueba2Parcial2 {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        scanner.useDelimiter("\n");
        int option = 0;

        GestorTareas gt = new GestorTareas();
        
        do {
            System.out.println("\nGESTOR DE TAREAS");
            System.out.println("1- Agregar Tarea");
            System.out.println("2- Mostrar Tareas");
            System.out.println("3- Completar Tarea");
            System.out.println("4- Salir \n");
            System.out.println("Elija una opción:");

            try {
                option = scanner.nextInt();
                switch (option) {
                    case 1:
                        System.out.print("Ingrese la nueva tarea: ");
                        String texto = scanner.next();
                        gt.agregarTarea(texto);
                        break;
                    case 2:
                        break;
                    case 3:
                        break;
                    default:
                        break;
                }
            } catch (InputMismatchException e) {
                scanner.nextLine();
                System.out.println("Favor ingrese una opción correcta");
            } catch (IOException e) {
                System.out.println("Error en disco.");
            }
        } while (option != 4);

    }

}
