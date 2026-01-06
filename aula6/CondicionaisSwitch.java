package aula6;

import java.util.Scanner;

public class CondicionaisSwitch {
  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);

    System.out.println("Qual time você torce?");
    System.out.println("(1) Corinthians");
    System.out.println("(2) Santos");
    System.out.println("(3) São Paulo");
    System.out.println("(4) Palmeiras");

    int resposta = scan.nextInt();
    String time = "";

    switch (resposta) {
      case 1:
        time = "Corinthians";
        break;
      case 2:
        time = "Santos";
        break;
      case 3:
        time = "São Paulo";
        break;
      case 4:
        time = "Palmeiras";
        break;
      default:
        System.out.println("Opção inválida");
        break;
    }

    if (!time.isEmpty()) {
      System.out.println("Time escolhido: " + time);
    }

    scan.close();
  }
}