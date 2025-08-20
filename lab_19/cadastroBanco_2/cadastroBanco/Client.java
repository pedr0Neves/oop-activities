package cadastroBanco;

import java.util.List;
import java.util.ArrayList;

class Client {
    /* atributos */
    private String clientId;
    private List<Account> accounts;

    /* metodos */

    public Client(String clientId) {
        this.clientId = clientId;
        accounts = new ArrayList<Account>();
    }

    public void addAccount(Account account) { this.accounts.add(account); }

    public java.lang.String toString() {
        String str = "- " + clientId + " [";

        for(int i=0; i<accounts.size(); i++){
            if(i == accounts.size()-1) { str += accounts.get(i).id; }
            else { str += accounts.get(i).id + ", "; }
        }
        str += "]";
        
        return str;
    }

    //GETS and SETS
    String getClientId() { return clientId; }
    void setClientId(String clientId) { this.clientId = clientId; }
    List<Account> getAccounts() { return accounts; }
    void setAccounts(List<Account> accounts) {
        this.accounts.clear();
        for(int i = 0; i < accounts.size(); i++) { addAccount(accounts.get(i)); }
    }
};