package cadastroBanco;

import java.util.List;
import java.util.ArrayList;

class BalanceManager {
    //O id da próxima operação dessa conta
    private int nextId;
    //A lista de operações realizadas
    private List<Operation> extract;
    private int balance;

    public BalanceManager() {
        nextId = 0;
        balance = 0;

        extract = new ArrayList<Operation>();
        extract.add(new Operation(nextId, Label.opening, 0, balance));
        nextId++;
    }

    //Adiciona value ao balance
    //Crie operação e adiciona ao vetor de operações
    //Incrementa o nextId
    public void addOperation(Label label, int value) {
        switch(label){
            case withdraw:
                balance -= value;
                extract.add(new Operation(nextId, label, -1*value, balance));
                nextId++;
                break;
            case deposit:
                balance += value;
                extract.add(new Operation(nextId, label, value, balance));
                nextId++;
                break;
            case fee:
                balance -= value;
                extract.add(new Operation(nextId, label, -1*value, balance));
                nextId++;
                break;
            case reverse:
                balance += -1*value;
                extract.add(new Operation(nextId, label, -1*value, balance));
                nextId++;
                break;
            default:
                break;
        }
    }

    int getBalance() { return this.balance; }
    List<Operation> getExtract() { return extract; }

    //metodo sobrescrito para retornar apenas as últimas qtdOp operações
    public List<Operation> getExtract(int qtdOp) {
        List<Operation> list = new ArrayList<Operation>();

        for(int i = extract.size()-qtdOp; i < extract.size(); i++) { list.add(extract.get(i)); }

        return list;
    }

    //retorna o valor do balance
    public String toString() {
        String str = "";
        str += balance;
        return str;
    }
}