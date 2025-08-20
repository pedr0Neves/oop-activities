package Cinema;

class Client {
    // Atributo privados da classe CLient, ambos do tipo String
    private String fone;
    private String id;

    /**
     * Construtor da classe Client, no qual receber dois valores passados como parâmetro e
     * cria um novo objeto
     * @param fone : valor atribuído ao atributo fone do cliente
     * @param id : valor atribuído ao atributo id do cliente
     */
    public Client(String fone, String id) {
        this.fone = fone;
        this.id = id;
    }

    // Métodos do tipo get

    /**
     * método no qual retorna um dado do tipo String que retrata o telefone do cliente
     * @return fone
     */
    public String getFone() {
        return this.fone;
    }

    /**
     * método no qual retorna um dado do tipo String que retrata o id do cliente
     * @return id
     */
    public String getId() {
        return this.id;
    }

    // Métodos do tipo set

    /**
     * método no qual insere um novo telenone em um objeto Cliente já criado
     * @param fone : nova String simbolizando fone
     */
    public void setFone(String fone) {
        this.fone = fone;
    }

    /**
     * método no qual insere um novo id em um objeto Cliente já criado
     * @param id : nova String simbolizando id
     */
    public void setId(String id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return id + ":" + fone;
    }
}