package Agenda;

import java.util.List;
import java.util.ArrayList;

class Contact {
    // Atríbutos privados e protegidos da classe Contact
    private String name;
    private List<Fone> fones;
    protected String prefix = "-"; //utilizado no toString

    public Contact() {
        super();
    }

    /**
     * Crie um ArrayList para o ATRIBUTO fones, se a variável
     * fones não for null, adicione todos os fones usando o método addFone
     * @param name nome do contato 
     * @param fones lista de telefone referente ao contato
     */
    public Contact(String name, List<Fone> fones) {
        this.name = name;
        this.fones = new ArrayList<Fone>(0);
        if(fones != null) {
            setFones(fones);
        }
    }

    /**
     * Se fone for válido, insira no atributo fones, se não, informe o erro
     * @param fone fone a ser adicionado
     */
    public void addFone(Fone fone) {
        if(fone.isValid()) {
            fones.add(fone);
        }
        else {
            System.out.println("fail: invalid number");
        }
    }

    /**
     * Se o índice existir no ArrayList, remova o telefone com esse índice
     * @param index índice que será removido array
     */
    public void rmFone(int index) {
        if(index >= 0 && index < fones.size()) {
            fones.remove(index);
        }
        else {
            System.out.println("fail: not found fone");
        }
    }
    
    /**
     * Use um contador para mostrar o índice do telefone
     * Use o toString do fone para adicioná-lo à saída
     * O resultado dever ficar assim:
     * "- david [0:oi:123] [1:tim:9081] [2:claro:5431]"
     * @return uma string referente a contato
     */
    public String toString() {
        String str = new String();
        str += prefix + " " + name;
        for(int i = 0; i < fones.size(); i++) {
            str += " [" + i + ":" + fones.get(i) + "]";
        }
        return str;
    }

    //GETS e SETS

    /**
     * getter do atríbuto nome
     * @return o nome do contato
     */
    public String getName() { return name; }

    /**
     * setter do atríbuto nome
     * @param name novo nome do contato
     */
    public void setName(String name) { this.name = name; }

    /**
     * getter da nova lista de telefones 
     * @return a nova lista de telefone do contato
     */
    public List<Fone> getFones() { return fones; }

    /**
     * setter da nova lista de telefones
     * limpe a lista de fones
     * utilize o addFone para adicionar apenas os fones válidos
     * @param fones lista de telefones
     */
    public void setFones(List<Fone> fones) {
        this.fones.clear();
        for(int i = 0; i < fones.size(); i++) {
            addFone(fones.get(i));
        }
    }
}