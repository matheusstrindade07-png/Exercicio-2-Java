/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.exercicio2;

import java.util.Scanner;

/**
 *
 * @author aluno
 */
public class Exercicio2 {

    public static void main(String[] args) {
        System.out.println("Digite um numero: ");
        
        
        Scanner s = new Scanner(System.in);
       
        int num = s.nextInt();
        
        if (num % 2 == 0) {
             System.out.println("Par");
        } else {
            System.out.println("Ímpar");
        }
    
    }
    
}
    