import java.util.Scanner;
import java.util.Stack;
import java.util.Queue;
import java.util.LinkedList;

public class Metodos {

    public int[][] llenarMatriz(Scanner sc) {
        System.out.println("Ingrese filas:");
        int n = sc.nextInt();

        System.out.println("Ingrese columnas:");
        int m = sc.nextInt();

        int[][] matriz = new int[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.println("Ingrese valor [" + i + "][" + j + "]");
                matriz[i][j] = sc.nextInt();
            }
        }

        return matriz;
    }

    public void mostrarMatriz(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
    }

    public Stack<ObjDato> pasarMatrizAPila(int[][] matriz) {
        Stack<ObjDato> pila = new Stack<>();

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                ObjDato o = new ObjDato(matriz[i][j]);
                pila.push(o);
            }
        }

        return pila;
    }

    public Queue<ObjDato> pilaAColaConCondicion(Stack<ObjDato> p) {

        Stack<ObjDato> aux = new Stack<>();
        Queue<ObjDato> cola = new LinkedList<>();

        while (!p.isEmpty()) {
            ObjDato o = p.pop();

            int num = o.getNumero();

            // 🔥 condiciones
            if (num % 2 == 0) {
                o.setNumero(num * 2);
            } else {
                o.setNumero(num + 1);
            }

            aux.push(o);
        }

        // reconstruir pila y llenar cola
        while (!aux.isEmpty()) {
            ObjDato o = aux.pop();
            p.push(o);
            cola.offer(o);
        }

        return cola;
    }

    public void mostrarPila(Stack<ObjDato> p) {
        for (ObjDato o : p) {
            System.out.print(o.getNumero() + " ");
        }
        System.out.println();
    }

    public void mostrarCola(Queue<ObjDato> c) {
        for (ObjDato o : c) {
            System.out.print(o.getNumero() + " ");
        }
        System.out.println();
    }
}