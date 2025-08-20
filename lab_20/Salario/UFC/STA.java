package UFC;

class STA extends Funcionario {
    /* atributo da classe STA */
    protected int nivel;

    /* metodos da classe STA */

    public STA(String nome, int nivel) {
        super(nome);
        super.maxDiarias = 1;
        this.nivel = nivel;
    }
    public int getNivel() { return this.nivel; }

    public int getSalario() { return 3000 + 300 * getNivel() + super.getSalario(); }

    public String toString() { return "sta:" + super.getNome() + ":" + getNivel() + ":" + getSalario() + "\n"; }
}