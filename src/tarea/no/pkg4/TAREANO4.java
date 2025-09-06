/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tarea.no.pkg4;

import java.util.Scanner;

/**
 *
 * @author castillo
 */
public class TAREANO4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner lector = new Scanner(System.in);
        int[] numeros = new int[5];
        int i;
        String pregunta;

        do {
            System.out.println("Ingrese 5 números:");
            for (i = 0; i < 5; i++) {
                numeros[i] = lector.nextInt();
            }

            System.out.println("Los números son:");
            for (i = 0; i < 5; i++) {
                System.out.println("Posición " + (i + 1) + ": " + numeros[i]);
            }

            System.out.println("¿Desea ingresar otros 5 números? (SI/NO)");
            pregunta = lector.next().toUpperCase();

        } while (pregunta.equals("SI"));
    }
}
   
