package Topic;

class Pass {
    /**
     * atríbutos privados da classe Pass
     */

    private String name;
    private int age;

    /**
     * métodos da classe Pass
     */

    /**
     * construtor da classe Pass, na qual é inserido em um passageiro o seu
     * nome e sua idade
     * @param name o nome do passageiro 
     * @param age a idade do passageiro
     */
    public Pass(String name, int age) {
        this.name = name;
        this.age = age;
    }

    /**
     * métodos do tipo getters da classe Pass
     */

    /**
     * método getter da idade
     * @return idade
     */
    public int getAge() { return this.age; }
    /**
     * método getter do nome
     * @return nome
     */
    public String getName() { return this.name; }

    /**
     * métodos do tipo setters da classe Pass
     */

    /**
     * método setter da idade
     * @param age a nova idade do passageiro
     */
    public void setAge(int age) { this.age = age; }
    /**
     * método setter do nome
     * @param name o novo nome do passageiro
     */
    public void setName(String name) { this.name = name; }

    /**
     * método do tipo boolen no qual retorna true caso o passageiro for idoso,
     * ou seja for maior ou igual a 65 anos, já retornará false caso o passageiro
     * for menor que 65
     * @return true ou false
     */
    public boolean isPriority() {
        if(getAge() >= 65) {
            return true;
        }
        return false;
    }

    /**
     * método no qual retorna uma String 
     * @return name:age
     */
    @Override
    public String toString() {
        String str = name + ":" + age;
        return str;
    }
}