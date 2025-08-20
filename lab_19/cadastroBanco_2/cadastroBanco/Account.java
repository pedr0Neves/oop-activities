package cadastroBanco;

abstract class Account {
    /* atributos */
    protected int id;
    protected float balance;
    protected String clientId;
    protected String type; //CC or CP

    /* metodos */
    public Account(int id, String clientId) {
        this.id = id;
        this.balance = (float)0;
        this.clientId = clientId;
    }
    //abstract method
    public abstract void monthlyUpdate();
    
    //saque
    public void withdraw(float value) {
        if(value <= balance) { balance -= value; }
        else { System.out.println("fail: saldo insuficiente"); }
    }

    //deposito
    public void deposit(float value) { balance += value; }

    //transferencia para outra conta
    public void transfer(Account other, float value) {
        withdraw(value);
        if(value <= getBalance()) { other.deposit(value); }
    }

    public String toString() { return id +":"+ clientId +":"+ balance +":"+ type; }

    //GETS and SETS
    int getId() { return id; }
    float getBalance() { return balance; }
    String getClientId() { return clientId; }
    String getType() { return type; }
}