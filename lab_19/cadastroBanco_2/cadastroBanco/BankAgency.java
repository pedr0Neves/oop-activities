package cadastroBanco;

import java.util.Map;
import java.util.HashMap;

class BankAgency {
    private Map<String, Client> clients;
    private Map<Integer, Account> accounts;
    private int nextAccountId = 0;

    //obtém conta ou lança excessão
    public BankAgency(){

        clients = new HashMap<String, Client>();
        accounts = new HashMap<Integer, Account>();

    }

    //se o cliente não existir
    //cria o cliente
    //cria uma conta poupança e uma conta corrent para o cliente
    //adiciona essas contas no vetor de contas e no vetor do cliente
    //adiciona o cliente no mapa de clientes
    public void addClient(String clientIdToAdd){

        if(clients.containsKey(clientIdToAdd))
            System.out.println("fail: cliente ja cadastrado");
        else{
            clients.put(clientIdToAdd, new Client(clientIdToAdd));

            Client c = clients.get(clientIdToAdd);
            int CcId = nextAccountId++;
            Account CcAccount = new CheckingAccount(CcId, clientIdToAdd);
            int CpId = nextAccountId++;
            Account CpAccount = new SavingsAccount(CpId, clientIdToAdd);
           
            
            c.addAccount(CcAccount);
            c.addAccount(CpAccount);
            

            accounts.put(CcId, CcAccount);
            accounts.put(CpId, CpAccount);
            

        }

    }
    //obtem o cliente e invoca as ações
    public void withdraw(int idConta, float valueToWithdraw){
        Account accountToWithdrawFrom = accounts.get(idConta);
        accountToWithdrawFrom.withdraw(valueToWithdraw);
    }


    public void deposit(int idConta, float valueToDeposit){
        Account accountToDeposiIn = accounts.get(idConta);
        accountToDeposiIn.deposit(valueToDeposit);
    }

    public void transfer(int IdcontaDe, int IdcontaPara, float valueToTransfer){
        Account accountToGive = accounts.get(IdcontaDe);
        Account accountToRecieve = accounts.get(IdcontaPara);

        if(accounts.containsKey(IdcontaDe) && accounts.containsKey(IdcontaPara)){
            accountToGive.withdraw(valueToTransfer);
            accountToRecieve.deposit(valueToTransfer);
        }
        else {  System.out.println("fail: conta nao encontrada");}

    }
    
    public void monthlyUpdate() { for(Integer id: accounts.keySet()) { accounts.get(id).monthlyUpdate(); } }

    public String toString(){
        String str = "Clients:" + "\n";
        for(String id: clients.keySet()) { str += clients.get(id) + "\n"; } // printa os clientes

        str += "Accounts:" + "\n";
        for(Integer id: accounts.keySet()) { str += accounts.get(id) + "\n"; } // printa as contas 

        return str;
    }
};