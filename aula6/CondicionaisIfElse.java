package aula6;

import java.util.Scanner;

public class CondicionaisIfElse {
  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);

    System.out.println("Qual a sua idade?");
    int idade = scan.nextInt();

    if (idade >= 18) {
      System.out.println("Pode dirigir");
    } else {
      System.out.println("Não pode dirigir");
    }

    scan.close();
  }
}
