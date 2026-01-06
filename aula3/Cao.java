package aula3;

public class Cao extends Animal {
  public Cao(String nome) {
    super(nome);
  }

  public void latir() {
    System.out.println(this.getNome() + " está latindo");
  }
}
