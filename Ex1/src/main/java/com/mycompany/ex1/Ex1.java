/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ex1;

import java.util.Scanner;

public class Ex1 {

    public static void main(String[] args) {
        
        Scanner entrada = new Scanner(System.in);
        
        int fatorial = 1, n;
        
        System.out.println("Digite um numero: ");
        n = entrada.nextInt();
        
        for(int i=1; i<=n; i++){
            fatorial*=i;
        }
        
        System.out.println("Fatorial de " + n + " = " + fatorial);
        
    }
}
