package Agenda;

import java.util.List;

class ContactStar extends Contact {
    //atríbutos privados de ContactStar
    private boolean star;

    public ContactStar() {
        super();
    }

    //contrutor default
    public ContactStar(String name, List<Fone> fones, boolean star) {
        super(name,fones);
        this.star = star;
    }
    
    //GETTERS E SETTERS
    
    /**
     * muda o prefixo e o valor de star
     * @param value pode ser verdadeiro ou falso
     */
    void setStar(boolean value) {
        this.star = value;
        if(this.getStar()) prefix = "@";
        else prefix = "-";
    }

    /**
     * retorna o valor de star
     * @return verdadeiro ou falso
     */
    boolean getStar() { return star; } 
}