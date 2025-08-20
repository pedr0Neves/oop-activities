package Agenda;

class Fone {
    // Atributos privados da classe Fone
    private String id;
    private String number;

    // Métodos pertencentes à classe Fone

    /**
     * Construtor no qual recebe dois parâmetros como argumento
     * @param id id do telefone
     * @param number número do telefone
     */
    public Fone(String id, String number) {
        this.id = id;
        this.number = number;
    }

    //verifica se o número é um número de telefone válido
    public static boolean validate(String number) {
        for(int i = 0; i < number.length(); i++) {
            if(number.codePointAt(i)<48 || number.codePointAt(i)>57) {
                if(number.codePointAt(i)!=40) { if(number.codePointAt(i)!=41) { if(number.codePointAt(i)!=46) { return false; } } }
            }
        }
        return true;
    }

    //utiliza o static validate para retornar se essa instancia do fone é valida
    public boolean isValid() {
        if(validate(number)) { return true; }
        return false;
    }

    /**
     * O resultado deve ficar assim
     * oi:1234
     */
    public String toString() {
        return id + ":" + number;
    }

    //GETS e SETS

    /**
     * getter do id do telefone
     * @return o id do telefone
     */
    public String getId() { return id; }

    /**
     * setter do novo id do telefone
     * @param id novo id do Fone
     */
    public void setId(String id) { this.id = id; }

    /**
     * getter do número referente ao telefone
     * @return o número do telefone
     */
    public String getNumber() { return number; }

    /**
     * setter do novo número do telefone
     * @param number o novo número do telefone
     */
    public void setNumber(String number) { this.number = number; }
}
