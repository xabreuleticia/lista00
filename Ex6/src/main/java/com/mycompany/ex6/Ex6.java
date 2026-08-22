/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ex6;

import java.util.Scanner;

public class Ex6 {

    public static void main(String[] args) {
        String gabarito[] = new String[8];
        String aluno[] = new String[8];
        int numero = 1, nota = 0, aprovacao = 0, i, j, soma = 0;
        
        Scanner entrada = new Scanner(System.in);
        
        for(i=1; i<=8; i++){
            System.out.println("Digite a resposta" + i + ": ");
            gabarito[i] = entrada.next();
        }
        
        for(i=0; i<=9; i++){
            System.out.println("Digite o numero do aluno: ");
            numero = entrada.nextInt();
            for(j=1; j<=8; j++){
                System.out.println("Digite a resposta" + j + ": ");
                aluno[j] = entrada.next();
            }
            for(j=1; j<=8; j++){
                if (gabarito[j].equals(aluno[j])){
                    nota++;
                }
            }
            if (nota>=6){
                aprovacao+=10;
            }
            nota = 0;
            System.out.println("Aluno" + numero + "| Nota: " + nota);
        }
        System.out.println("Porcentagem de aprovacao: " + aprovacao + "%");
    }
}
