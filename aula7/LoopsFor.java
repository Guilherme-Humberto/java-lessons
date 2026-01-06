package aula7;

import java.util.Scanner;

public class LoopsFor {
  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);

    System.out.println("A contagem regressiva começa em: ");
    int contador = scan.nextInt();

    for (int i = contador; i > 0; i--) {
      System.out.println("Contagem: " + i);
    }

    scan.close();
  }
}
