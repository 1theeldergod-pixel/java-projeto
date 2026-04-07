/*
Crie uma exceção chamada TemperaturaInvalidaException. Crie uma classe Frigobar com o atributo temperatura. 
O frigobar só aceita temperaturas entre -5°C e 10°C. 
Se o usuário tentar configurar fora disso, lance a exceção. 
No Main, peça a temperatura e trate o erro.
 */

package com.mycompany.exercicio59;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author SILVANACOLLING
 */
public class EXERCICIO59 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Frigobar f = null;
        String continua = "s";

        // Usamos equalsIgnoreCase para facilitar a vida do usuário
        while (continua.equalsIgnoreCase("s")) {
            try {
                System.out.print("Nome do Frigobar: ");
                String n = entrada.nextLine();
                
                System.out.print("Temperatura: ");
                int t = entrada.nextInt();
                entrada.nextLine(); // Limpa o buffer após ler o número

                f = new Frigobar(n, t);
                System.out.println("Sucesso: " + f.getNome() + " configurado a " + f.getTemperatura() + "°C");
                
            } catch (TemperaturaInvalidaException m) {
                System.out.println("ERRO DE VALIDAÇÃO: " + m.getMessage());
            } catch (InputMismatchException m) {
                System.out.println("ERRO: Digite apenas números inteiros!");
                entrada.nextLine(); // Limpa o buffer do erro
            }

            System.out.print("Deseja configurar outro frigobar? (s/n): ");
            continua = entrada.nextLine();

            if (continua.equalsIgnoreCase("n")) {
                System.out.println("Saindo...");
            } else if (!continua.equalsIgnoreCase("s")) {
                System.out.println("Opção inválida, encerrando programa.");
                continua = "n"; // Força a saída
            }
        }
        entrada.close();
    }
}