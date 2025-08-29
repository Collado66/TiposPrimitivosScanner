/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tiposprimitivosscanner;

/**
 *
 * @author marce
 */


import java.util.Scanner;

public class TiposPrimitivosScanner {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Declaração de variáveis primitivas
        int num1, num2, soma;

        // Entrada de dados
        System.out.print("Digite o primeiro número: ");
        num1 = scanner.nextInt();

        System.out.print("Digite o segundo número: ");
        num2 = scanner.nextInt();

        // Processamento (soma dos números)
        soma = num1 + num2;

        // Saída de dados
        System.out.println("A soma é: " + soma);

        // Fechando o scanner
        scanner.close();
    }
}
