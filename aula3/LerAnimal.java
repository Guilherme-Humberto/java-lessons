package aula3;

public class LerAnimal {
  public static void main(String[] args) {
    Cao cao = new Cao("Zoe");
    Peixe peixe = new Peixe("Zeca");

    System.out.println("Nome do cao: " + cao.getNome());
    System.out.println("Nome do peixe: " + peixe.getNome());

    cao.latir();
    peixe.nadar();
  }
}
