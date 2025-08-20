package cadastroBanco;

import java.util.List;

class Account {
    //O número da conta
    private int id;
    private BalanceManager balanceManager;

    // inicializa id, balanceManager e inicia a account com a operação de "abertura".
    public Account(int id) {
        this.id = id;
        this.balanceManager = new BalanceManager();
    }
    //só realiza a operação se houver dinheiro suficiente na conta
    public boolean withdraw(int value) {
        if(balanceManager.getBalance() < value) {
            System.out.println("fail: insuficient balance");
            return false;
        }
        balanceManager.addOperation(Label.withdraw, value);
        return true;
        
    }

    //retira o dinheiro, mesmo que o balance fique negativo
    public boolean fee(int value) {
        if(value > 0) {
            balanceManager.addOperation(Label.fee, value);
            return true;
        }

        return false;
    }

    //se o índice for válido e representar uma operação de fee
    //adicione o mesmo valor tarifado, mas com label de reverse
    public boolean reverse(int index) {
        List<Operation> feeToSearch = balanceManager.getExtract();

        if(index >= 0 && index < feeToSearch.size()) {
            if(feeToSearch.get(index).getLabel().equals(Label.fee)) {
                balanceManager.addOperation(Label.reverse, feeToSearch.get(index).getValue());
                return true;
            }
            else {
                System.out.println("index " + index + " is not a fee");
            }
        } 
        else { System.out.println("index " + index + " invalid"); }
        
        return false;
    }

    //adiciona valor à conta
    public boolean deposit(Label label, int value) {
        if(value > 0){
            balanceManager.addOperation(label, value);
            return true;
        }

        System.out.println("fail: invalid value");
        return false;
    }
    public String toString() { return "conta: " +id+ " saldo: " + balanceManager.getBalance(); }

    BalanceManager getBalanceManager() { return balanceManager; }
}