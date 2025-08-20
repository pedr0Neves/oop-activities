package Agenda;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

class Agenda {
    // Atríbuto privado de Agenda
    private List<Contact> contacts;

    // Métodos da classe Agenda

    /**
     * Construtor default de Agenda
     */
    public Agenda() {
        contacts = new ArrayList<Contact>(0);
    }

    /**
     * retorna a posição do contato com esse nome no vetor ou -1 se não existir.
     */
    private int findPosByName(String name) {
        for(int i = 0; i < contacts.size(); i++) {
            if(contacts.get(i).getName().equals(name)) { return i; }
        }
        return -1;
    }

    /**
     * retorna o objeto contato com esse nome ou null se não existir
     * utilize o método findPos
     * @param name nome a ser procurado dentro da Agenda
     * @return retorna o contato caso ele exista ou null caso não
     */
    public Contact findContact(String name) {
        if(findPosByName(name) == -1) { return null; }
        return contacts.get(findPosByName(name));
    }

    /**
     * se nenhum contato existir com esse nome, adicione
     * se ja existir, faça o merge adicionando os telefones
     * se tiver adicionado um novo contato, ordene a lista para ficar em ordem alfabética
     * @param contact contato a ser adicionado na agenda
     */
    public void addContact(Contact contact) {
        if(findContact(contact.getName()) == null) {
            contacts.add(contact);

            // o código para ordenação da lista já está pronto logo abaixo, não precisa mexer nele.
            this.contacts.sort(new Comparator<Contact>() {
                @Override
                public int compare(Contact arg0, Contact arg1) {
                    return ((Contact) arg0).getName().compareTo(((Contact)arg1).getName());
                }
            });
        }
        else {
            for(int i = 0; i < contact.getFones().size(); i++) {
                if(!findContact(contact.getName()).getFones().contains(contact.getFones().get(i))) {
                    findContact(contact.getName()).addFone(contact.getFones().get(i));
                }
            }
        }
    }

    public void rmContact(String name) {
        if(findPosByName(name) == -1) {
            System.out.println("fail: this contact dont exist.");
            return;
        }
        contacts.remove(findPosByName(name));
    }

    /**
     * Monte uma lista auxiliar procurando no .toString() de cada contato
     * se ele possui a substring procurada.
     * @param pattern nome/telefone a ser procurado
     * @return uma lista auxiliar contendo todos os contatos que possuem pattern
     */
    public List<Contact> search(String pattern) {
        // nova lista para auxiliar a busca
        List<Contact> searchContact = new ArrayList<Contact>(0);

        for(int i = 0; i < contacts.size(); i++) {
            if(contacts.get(i).getName().contains(pattern)) {
                searchContact.add(contacts.get(i));
            }
            else {
                for(int j = 0; j < contacts.get(i).getFones().size(); j++) {
                    if(contacts.get(i).getFones().get(j).getNumber().contains(pattern)) {
                        searchContact.add(contacts.get(i));
                        break;
                    }
                }
            }
        }

        return searchContact;
    }

    public List<Contact> getContacts() { return contacts; }

    public String toString() {
        String str = new String();
        for(int i = 0; i < contacts.size(); i++) {
            str += contacts.get(i) + "\n";
        }
        return str;
    }
}
