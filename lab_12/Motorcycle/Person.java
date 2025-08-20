package Motorcycle;

class Person {
    /**
     * atríbutos privados da classe Person
     */

    private String name;
    private int age;

    /**
     * métodos pertencentes a classe Person
     */
    
    /**
     * construtor do objeto Person
     * @param name nome atríbuído ao sujeito
     * @param age idade atribuída ao sujeito
     */
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    /**
     * métodos do tipo get que retornam os atríbutos
     * privados da classe Person
     */

    /**
     * getName:
     * @return nome da pessoa
     */
    public String getName() { return this.name; }
    /**
     * getAge:
     * @return idade da pessoa
     */
    public int getAge() { return age; }

    /**
     * método no qual retorna um tipo String contendo
     * [name:age] da pessoa
     */
    @Override
    public String toString() {
        return "[" + name + ":" + age + "]";
    }
}