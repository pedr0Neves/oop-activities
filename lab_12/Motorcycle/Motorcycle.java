package Motorcycle;

class Motorcycle {
    /**
     * atríbutos privados da classe Motorcycle
     */

    private Person person; //agregacao
    private int power;
    private int time;

    /**
     * métodos pertencentes a classe Motorcycle
     */

    /**
     * construtor da classe Motorcycle 
     * inicia o atributo power, time com zero e person com null
     * @param power 
     */
    public Motorcycle(int power) {
        this.power = power;
        this.time = 0;
        this.person = null;
    }

    /**
     * métodos do tipo get no qual retornam os atrítbutos
     * privados da classe Motorcycle
     */

    /**
     * getPower:
     * @return a energia disponivel da motocicleta
     */
    public int getPower() { return this.power; }
    /**
     * getTime:
     * @return a quantidade de tempo em minutos que a moto foi usada
     */
    public int getTime() { return this.time; }
    /**
     * getPerson:
     * @return a pessoa no qual ta andando na moto
     */
    public Person getPerson() { return this.person; }

    /**
     * método utilizado para comprar mais tempo em minutos
     * @param time tempo a ser adicionado no atríbuto time
     */
    public void buy(int time) {
        this.time = getTime() + time;
    }


    /**
     * método do tipo boolean que retorna true caso a moto estiver vazia
     * e dê para inserir uma pessoa na moto, retorna false caso a moto tiver
     * ocupada
     * @param person pessoa ao qual vai conduzir a moto
     * @return true ou false
     */
    public boolean enter(Person person) {
        if(getPerson() == null) {
            this.person = person;
            return true;
        }
        System.out.println("fail: moto ocupada");
        return false;
    }

    /**
     * método no qual é usado para deixar a motocicleta vazia
     * se houver uma person, retira e coloca null dentro dela
     * se não houver ninguém retorna null
     * @return null caso não tenha ninguem e person caso tenha
     */
    public Person leave() {
        if(getPerson() != null) {
            Person retorna = getPerson();
            this.person = null;
            return retorna;
        }
        System.out.println("fail: moto vazia");
        return null;
    }

    /**
     * método no qual é usado para pilotar a moto
     * caso a pessoa tenha mais de 10 anos, não poderá andar na moto;
     * caso não tenha tempo e caso o tempo acabe a moto irar parar
     * @param time será o tempo andando na moto
     */
    public void drive(int time) {
        String str;
        if(getPerson().getAge() <= 10 && getPerson().getAge() > 0) {
            if(getTime() == 0) {
                str = "fail: time zerado";
                System.out.println(str);
                return;
            }

            if(time >= getTime()) {
                str = "fail: andou " + getTime() + " min e acabou o time";
                System.out.println(str);
                return;
            }

            this.time = getTime() - time;
            if(getTime() < 0) { this.time = 0; }
            return;
        }
        str = "fail: muito grande para andar de moto";
        System.out.println(str);
    }

    //buzinar
    /**
     * método utilizado para o uso da buzina, no qual
     * só pode ser utilizado quando tiver power, a quantidade de 
     * 'e' será com base no power da moto
     */
    public void honk() {
        if(getPerson() == null) {
            System.out.println("fail: moto vazia");
            return;
        }
        int i = 0;
        if(getPower() > 0) {
            System.out.print("P");
            while(getPower() != i) {
                System.out.print("e");
                i++;
            }
            System.out.println("m");
        }
    }

    /**
     * método no qual retorna um tipo String contendo
     * power: power, minutos: time, person: [name:age] da pessoa
     */
    @Override
    public String toString() {
        String str = "power: " + power;
        str += ", minutos: " + time;
        str += ", person: " + person;
        return str;
    }
}
