package aula5;

import java.util.Scanner;

public class LerDadosDoTeclado {
  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);

    System.out.println("Digite seu nome: ");
    String nome = scan.next();

    System.out.println("Informe sua idade: ");
    int idade = scan.nextInt();

    System.out.println("Informe seu altura: ");
    Double altura = scan.nextDouble();

    System.out.println("Vocé é maior de idade?");
    Boolean maiorDeIdade = scan.nextBoolean();

    System.out.println("Informe sua profissão: ");
    String profissao = scan.next();

    System.out.println("---------- ");
    System.out.println("Nome: " + nome);
    System.out.println("Idade: " + idade);
    System.out.println("Altura: " + altura);
    System.out.println("Maior de idade?: " + maiorDeIdade);
    System.out.println("Profissão: " + profissao);

    scan.close();

  }
}
