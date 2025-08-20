package Tamagotchi;

class Pet {
    private int energyMax, hungryMax, cleanMax;
    private int energy, hungry, shower;
    private int diamonds;
    private int age;
    private boolean alive;

    // Atribui o valor de energia
    // Se o valor ficar abaixo de 0, o pet morre de fraqueza
    // Garanta que os valores ficarão no interalo 0 - max
    // Use esse modelo para fazer os outros métodos set
    void setEnergy(int value){
        if(value <= 0){
            this.energy = 0;
            System.out.println("fail: pet morreu de fraqueza");
            this.alive = false;
        }
        else if(value > this.energyMax) { this.energy = this.energyMax; }
        else { this.energy = value; }
    }

    public void setHungry(int value) {
        if(value <= 0) {
            this.hungry = 0;
            System.out.println("fail: pet morreu de fome");
            this.alive = false;
        }
        else if(value > this.hungryMax) { this.hungry = this.hungryMax; }
        else { this.hungry = value; }
    }

    void setClean(int value) {
        if (value <= 0) {
            this.shower = 0;
            System.out.println("fail: pet morreu de sujeira");
            this.alive = false;
        }
        else if(value > this.cleanMax) { this.shower = this.cleanMax; }
        else { this.shower = value; }
    }

    public Pet(int energy, int hungry, int shower) {
        this.age = 0;
        this.diamonds = 0;
        this.energyMax = energy;
        setEnergy(this.energyMax);
        this.hungryMax = hungry;
        setHungry(this.hungryMax);
        this.cleanMax = shower;
        setClean(this.cleanMax);
        this.alive = true;
    }

    @Override
    public String toString() {
        String str = "E:" + energy + "/" + energyMax + ", ";
        str += "S:" + hungry + "/" + hungryMax + ", ";
        str += "L:" + shower + "/" + cleanMax + ", ";
        str += "D:" + diamonds + ", I:" + age + "\n";
        return str;
    }

    private boolean testAlive() {
        return alive;
    }

    // Invoca o método testAlive para verificar se o pet esta vivo
    // Se estiver vivo, altere os atributos utilizando os métodos set e get
    public void play(){
        if(!testAlive()) {
            System.out.println("fail: pet esta morto"); 
            return; 
        }
        setEnergy(getEnergy() - 2);
        setHungry(getHungry() - 1);
        setClean(getClean() - 3);
        diamonds += 1;
        age += 1;
    }

    public void shower() {
        if(!testAlive()) { 
            System.out.println("fail: pet esta morto"); 
            return; 
        }
        setEnergy(getEnergy() - 3);
        setHungry(getHungry() - 1);
        setClean(getCleanMax());
        age += 2;
    }

    public void eat() {
        if(!testAlive()) {
            System.out.println("fail: pet esta morto"); 
            return; 
        }
        setEnergy(getEnergy() - 1);
        setHungry(getHungry() + 4);
        setClean(getClean() - 2);
        age += 1;
    }

    public void sleep() {
        if(!testAlive()) {
            System.out.println("fail: pet esta morto"); 
            return;
        }
        if(getEnergy() > getEnergyMax() - 5) { 
            System.out.println("fail: nao esta com sono");
            return; 
        }
        setHungry(getHungry() - 1);
        setClean(getClean());
        while(getEnergyMax() != getEnergy()) {
            setEnergy(getEnergy() + 1);
            age += 1;
        }

    }

    //Métodos GET
    int getClean() { return shower; }
    int getHungry() {  return hungry; }
    int getEnergy() { return energy; }
    int getEnergyMax() { return energyMax; }
    int getCleanMax() { return cleanMax; }
    int getHungryMax() { return hungryMax; }
}
