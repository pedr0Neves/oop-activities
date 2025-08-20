package UFC;

class Tercerizado extends Funcionario {
    /* atributos da classe tercerizado */
    protected int horas;
    protected boolean isSalubre = false;

    /* metodos da classe Tercerizado */

    public Tercerizado(String nome, int horas, String isSalubre) {
        super(nome);
        super.maxDiarias = 0;
        this.horas = horas;
        if(isSalubre.equals("sim")) { this.isSalubre = true; }
        else { this.isSalubre = false; }
    }

    public int getHoras() { return this.horas; }
    public String getIsSalubre() {
        if(isSalubre) { return "sim"; }
        return "nao";
    }

    public int getSalario() {
        int salario = 4*getHoras() + super.getSalario();
        if(getIsSalubre().equals("sim")) { salario += 500; }

        return salario;
    }

    @Override
    public void addDiaria() { System.out.println("fail: terc nao pode receber diaria"); }
    public String toString() { return "ter:" + super.getNome() + ":" + getHoras() + ":" + getIsSalubre() + ":" + getSalario() + "\n"; }
}
