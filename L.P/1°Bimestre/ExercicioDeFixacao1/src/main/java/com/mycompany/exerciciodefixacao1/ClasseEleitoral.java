/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

/*1. Classe Eleitoral
Crie um programa que, dada a idade de uma pessoa, verifique sua classe eleitoral:
• Menor que 16 anos: não pode votar.
• Com 16 ou 17 anos ou mais que 65 anos: votar é facultativo.
• Entre 18 e 65 anos (inclusive): votar é obrigatório.*\

package com.mycompany.exerciciodefixacao1;

/**
 *
 * @author Isabela
 */
import java.util.Scanner;
public class ClasseEleitoral {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Digite sua idade: ");
        int idade = scan.nextInt();
        
        if(idade < 16)
        {
            System.out.println("Não pode votar!");
        }
        else if ((idade >= 16 && idade < 18) || idade > 65)
        {
            System.out.println("Voto facultativo!");
        }
        else
        {
            System.out.println("Votar é obrigatório!");
        }
        scanner.close();
    }

}
