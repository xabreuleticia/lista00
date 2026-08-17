/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ex2;

import java.util.Scanner;

/**
 *
 * @author 1553571
 */
public class Ex2 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        int x, y, z;
        
        System.out.println("Digite um numero: ");
        x = entrada.nextInt();
        System.out.println("Digite um numero: ");
        y = entrada.nextInt();
        System.out.println("Digite um numero: ");
        z = entrada.nextInt();

        int []vetor = {x, y, z};
        int maior = vetor[0];
        int menor = vetor[0];
        
        for(int i=0; i<vetor.length; i++){
            if (vetor[i] > maior){
                maior = vetor[i];
            }
            if (vetor[i] < menor){
                menor = vetor[i];
            }
        }
        System.out.println("O maior deles = " + maior);
        System.out.println("O menor deles = " + menor);
        
        if (x>=y && x<=z){
            System.out.println("X esta no intervalo");
        }
        else{
            System.out.println("X nao esta no intervalo");
        }
        
        if (x%y==0 && x%z==0){
            System.out.println(x + " e divisivel por " + y + " e " + z);
        }
        else{
            System.out.println(x + " nao e divisivel por " + y + " e " + z);
        }
        
       
    }
}
