package aula7;

import java.util.Scanner;

public class LoopsWhile {
  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);

    System.out.println("A contagem regressiva começa em: ");
    int contador = scan.nextInt();

    while (contador > 0) {
      contador = contador - 1;
      System.out.println("Contagem: " + contador);
    }

    scan.close();
  }
}
