/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ex4;

import java.util.Scanner;

public class Ex4 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int m,n; 
        
        System.out.println("Digite um numero: ");
        n = entrada.nextInt();
        
        System.out.println("Digite um numero: ");
        m = entrada.nextInt();
        
        int[] X = new int[n];
        int[] Y = new int[m];
        int[] Z = new int[n + m];
        
        System.out.println("Digite os elementos de X:");
        for (int i = 0; i < n; i++) {
            System.out.println("Digite um numero: ");
            X[i] = entrada.nextInt();
        }

        System.out.println("Digite os elementos de Y:");
        for (int i = 0; i < m; i++) {
            System.out.println("Digite um numero: ");
            Y[i] = entrada.nextInt();
        }
        
        int tamanhoZ = 0;

        for (int i = 0; i < n; i++) {
            boolean repetido = false;

            for (int j = 0; j < tamanhoZ; j++) {
                if (X[i] == Z[j]) {
                    repetido = true;
                }
            }

            if (repetido == false) {
                Z[tamanhoZ] = X[i];
                tamanhoZ++;
            }
        }

        for (int i = 0; i < m; i++) {
            boolean repetido = false;

            for (int j = 0; j < tamanhoZ; j++) {
                if (Y[i] == Z[j]) {
                    repetido = true;
                }
            }

            if (repetido == false) {
                Z[tamanhoZ] = Y[i];
                tamanhoZ++;
            }
        }

        System.out.println("Vetor uniao Z:");

        for (int i = 0; i < tamanhoZ; i++) {
            System.out.print(Z[i] + " ");
        }
       
    }
}
