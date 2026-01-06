package aula3;

public class Peixe extends Animal {
  public Peixe(String nome) {
    super(nome);
  }

  public void nadar() {
    System.out.println(this.getNome() + " está nadando");
  }
}
