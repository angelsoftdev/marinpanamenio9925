/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package marinpanamenio9925;

import java.util.Scanner;

/**
 *
 * @author angel
 */
public class Main {

    public static void main(String[] args) {

        int cantidad_elementos = 5;

        int[] numeros_desordenados = new int[cantidad_elementos];
        int[] numeros_ordenados;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Por favor ingrese " + cantidad_elementos + " numeros enteros de manera desordenada:");

        for (int i = 0; i < numeros_desordenados.length; i++) {
            System.out.print("Elemento " + (i + 1) + ": ");
            numeros_desordenados[i] = scanner.nextInt();
        }

        System.out.println("Usted digitó los siguientes numeros: ");

        for (int j = 0; j < numeros_desordenados.length; j++) {
            System.out.print(numeros_desordenados[j] + " ");
        }
        System.out.println();

        numeros_ordenados = ordenar(numeros_desordenados);

        System.out.print("Los numeros ordenados son: ");

        for (int k = 0; k < numeros_ordenados.length; k++) {
            System.out.print(numeros_ordenados[k] + " ");
        }

        scanner.close();
    }

    public static int[] ordenar(int[] arreglo) {
        int[] copia = arreglo.clone();

        for (int i = 0; i < copia.length - 1; i++) {
            for (int j = 0; j < copia.length - 1 - i; j++) {
                if (copia[j] > copia[j + 1]) {
                    int temp = copia[j];
                    copia[j] = copia[j + 1];
                    copia[j + 1] = temp;
                }
            }
        }

        return copia;
    }
    
}
