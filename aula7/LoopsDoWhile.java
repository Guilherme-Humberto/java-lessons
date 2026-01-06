package aula7;

import java.util.Scanner;

public class LoopsDoWhile {
  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);

    System.out.println("A contagem regressiva começa em: ");
    int contador = scan.nextInt();

    do {
      contador = contador - 1;
      System.out.println("Contagem: " + contador);
    } while (contador > 0);

    scan.close();
  }
}
