package UFC;

class Professor extends Funcionario {
    /* atributos da classe Professor */
    protected String classe;

    /* metodos da classe Professor */

    //inicializa classe e muda maxDiarias para 2
    public Professor(String nome, String classe) {
        super(nome);
        super.maxDiarias = 2;
        this.classe = classe;
    }
    public String getClasse() { return this.classe; }

    //lógica do salário do professor
    //usa o super.getSalario para pegar bonus e diarias
    public int getSalario() {
        int salario = super.getSalario();
        String valor = getClasse();
        switch(valor){
            case "A":
                salario += 3000;
                break;
            case "B":
                salario += 5000;
                break;
            case "C":
                salario += 7000;
                break;
            case "D":
                salario += 9000;
                break;
            case "E":
                salario += 11000;
                break;
            default:
            break;
        }

        return salario;
    }
    public String toString() { return "prof:" + super.getNome() + ":" + getClasse() + ":" + getSalario() + "\n"; }
}
