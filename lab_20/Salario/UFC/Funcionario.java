package UFC;

abstract class Funcionario {
  /* atributos privados da classe Funcionario */
  protected String nome;
  protected int bonus;
  protected int diarias;
  protected int maxDiarias;

  /* metodos publicos da classe Funcionario */

  public Funcionario(String nome) {
    this.nome = nome;
    this.diarias = 0;
  }

  public String getNome() { return this.nome; }
  public void setBonus(int bonus) { this.bonus = bonus; }

  //se não atingiu o máximo, adicione mais uma diária
  //se atingiu o máximo, lance uma MsgException
  public void addDiaria() {
    if(diarias < maxDiarias) { diarias++; }
    else System.out.println("fail: limite de diarias atingido");
  }

  //retorna bonus + diarias * 100
  public int getSalario() { return this.bonus + this.diarias*100; }
}
