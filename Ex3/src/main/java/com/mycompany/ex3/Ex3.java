/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ex3;

import java.util.Scanner;

public class Ex3 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int n;

        System.out.println("Digite o numero de alunos:");
        n = entrada.nextInt();

        int[] modular = new int[n];
        int[] calculo = new int[n];

        System.out.println("Digite as matriculas de Programacao Modular:");
        for (int i = 0; i < n; i++) {
            System.out.println("Digite uma matricula:");
            modular[i] = entrada.nextInt();
        }

        System.out.println("Digite as matriculas de Calculo:");
        for (int i = 0; i < n; i++) {
            System.out.println("Digite uma matricula:");
            calculo[i] = entrada.nextInt();
        }

        System.out.println("Alunos matriculados nas duas disciplinas:");

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < n; j++) {

                if (modular[i] == calculo[j]) {
                    System.out.println(modular[i]);
                    break;
                }
            }
        }
    }
}
