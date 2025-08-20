package Carro;

class Car {
    // dados privados
    private int pass; // Passageiros
    private int passMax; // limite de Passageiros
    private int gas; // tanque
    private int gasMax; // limite do tanque
    private int km; // quantidade de quilometragem

    // dados publicos
    /**
     * Construtor default da classe Car, quando um onjeto do tipo Car
     * for criado, irá inicializar todas a variáveis como pass, gas e km com 0
     * já passMax e gasMax serão inicializados com valores já estabelecidos maximos
     */
    Car() {
        gas = 0;
        pass = 0;
        passMax = 2;
        km = 0;
        gasMax = 100;
    }

    /**
     * Metódo no qual permite algum passageiro entrar no objeto Car, sendo
     * esse permitido no máximo até dois passageiros
     */
    void enter() {
        if(pass < passMax) {
            pass++;
        }
        else {
            System.out.println("fail: limite de pessoas atingido");
        }
    }

    /**
     * Metódo no qual permite algum passageiro sair do objeto Car, dando inválido
     * quando o carro estiver sem nenhum passageiro
     */
    void leave() {
        if(pass > 0) {
            pass--;
        }
        else {
            System.out.println("fail: nao ha ninguem no carro");
        }
    }

    /** 
     * Metódo no qual o carro é abastecido com x, sendo o máximo de gás permitido
     * o limite estabelecido em gasMax
     */
    void fuel(int gas) {
        if(this.gas < gasMax) {
            this.gas += gas;
            if (this.gas > gasMax) {
                this.gas = 100;
            }
        } else {
            System.out.println("fail: limite de gas atingido");
        }
    }

    /**
     * Metódo no qual permite o usuário a dirigir o obejeto Car, sendo para isso
     * necessário ter mais que 1 passageiros e ter mais que 0 de gás
     * @param km
     */
    void drive (int km) {
        if(pass != 0) {
            if(this.gas == 0) {
                System.out.println("fail: tanque vazio");
                return;
            }
            this.km += km;
            this.gas -= km;
            if(this.gas <= 0) {
                System.out.println("fail: tanque vazio apos andar " + (km + gas) + " km");
                this.km += gas;
                this.gas = 0;
            }
        }
        else {
            System.out.println("fail: nao ha ninguem no carro");
        }
    }

    @Override
    public String toString() {
        /* String str = "pass: " + pass + ", gas: " + gas + ", km: " + km;
        return str; */
        return "pass: " + pass + ", gas: " + gas + ", km: " + km;
    }
}