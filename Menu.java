import java.util.Scanner;
import java.util.Stack;
import java.util.Queue;

public class Menu {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Metodos m = new Metodos();

        int[][] matriz = null;
        Stack<ObjDato> pila = new Stack<>();
        Queue<ObjDato> cola;

        boolean seguir = true;

        while (seguir) {

            System.out.println("\n--- MENU PUNTO 14 ---");
            System.out.println("1) Llenar matriz");
            System.out.println("2) Mostrar matriz");
            System.out.println("3) Pasar matriz a pila");
            System.out.println("4) Mostrar pila");
            System.out.println("5) Pasar pila a cola con condiciones");
            System.out.println("6) Mostrar cola");
            System.out.println("7) Salir");

            int opt = sc.nextInt();

            switch (opt) {

                case 1:
                    matriz = m.llenarMatriz(sc);
                    break;

                case 2:
                    if (matriz != null) {
                        m.mostrarMatriz(matriz);
                    } else {
                        System.out.println("Primero llene la matriz");
                    }
                    break;

                case 3:
                    if (matriz != null) {
                        pila = m.pasarMatrizAPila(matriz);
                    } else {
                        System.out.println("Primero llene la matriz");
                    }
                    break;

                case 4:
                    m.mostrarPila(pila);
                    break;

                case 5:
                    if (!pila.isEmpty()) {
                        cola = m.pilaAColaConCondicion(pila);
                        System.out.println("Proceso realizado");
                        m.mostrarCola(cola);
                    } else {
                        System.out.println("La pila esta vacia");
                    }
                    break;

                case 6:
                    System.out.println("Use opcion 5 primero");
                    break;

                case 7:
                    seguir = false;
                    System.out.println("Fin del programa");
                    break;

                default:
                    System.out.println("Opcion invalida");
                    break;
            }
        }

        sc.close();
    }
}