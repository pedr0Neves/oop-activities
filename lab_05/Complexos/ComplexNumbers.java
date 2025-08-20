package Complexos;

class ComplexNumber {
    private double real;
    private double imaginary;

    /**
     * Construtor da classe ComplexNumbers, no qual recebe dois argumentos passados como 
     * parâmetros da função, no qual esses são:
     * @param real : recebe o valor da parte real do número complexo
     * @param imaginary : recebe o valor da parte imaginária don número complexo
     */
    public ComplexNumber(double real, double imaginary) {
        this.real = real;
        this.imaginary = imaginary;
    }

    /**
     * método no qual recebe um obejto da classe ComplexNumbers como argumento passado
     * como parâmetro, e compara esse objeto com o obejto no qual chamou o método, retornando 
     * true caso tenham os mesmos atributos e false caso contrário:
     * @param Numbers : número do tipo complexo com uma parte real e uma parte imaginária
     * @return : retorna true caso sejam iguais e false caso sejam difernetes
     */
    public boolean equals(ComplexNumber numbers) {
        if(this.real != numbers.real || this.imaginary != numbers.imaginary) {
            return false;
        }
        return true;
    }

    /**
     * função sobrecarregada no qual retorna uma String para com o seguinte formato,
     * (real + imaginary*i):
     * @return : retorna uma string
     */
    @Override
    public String toString() {
        return "(" + String.format("%.2f", getReal()) + " + " + String.format("%.2f", getImaginary()) + "i)";
    }

    // Métodos do tipo get
    /**
     * método que retorna a chamada um número tipo double como sendo
     * a parte real do número complexo 
     * @return : a parte real da classe ComplexNumbers do tipo double
     */
    public double getReal() {
        return this.real;
    }

    /**
     * método que retorna a chamada um número tipo double como sendo
     * a parte imaginária do número complexo
     * @return : a parte imaginário da classe ComplexNumbers do tipo double
     */
    public double getImaginary() {
        return this.imaginary;
    }

    // Métodos do tipo set
    /**
     * método que coloca um valor double no atributo real do objeto ComplexNumber  
     */
    public void setReal(double value) {
        this.real = value;
    }

    /**
     * método que coloca um valor double no atributo imaginary do objeto ComplexNumber 
     */
    public void setImaginary(double value) {
        this.imaginary = value;
    }

    // Métodos para fazer operações com obejtos do tipo ComplexNumebers
    /**
     * Método que faz a operação de soma de dois números complexos, utiliza um objeto do tipo
     * ComplexNumber passado como parâmetro da função e retorna um novo objeto da mesma classe
     * @param number : obejto do tipo ComplexNumber, com atributo do tipo real e imaginário
     * @return : retorna uma referência para um novo objeto do tipo ComplexNumber
     */
    public ComplexNumber sum(ComplexNumber number) {
        double real_result = getReal() + number.getReal();
        double imaginary_result = getImaginary() + number.getImaginary();
        return new ComplexNumber(real_result, imaginary_result);
    }

    /**
     * Método que faz a operação de subtração de dois números complexos, utiliza um objeto do tipo
     * ComplexNumber passado como parâmetro da função e retorna um novo objeto da mesma classe
     * @param number : objeto do tipo ComplexNumber, com atributo do tipo real e imaginário
     * @return : retorna uma referência para um novo objeto do tipo ComplexNumber
     */
    public ComplexNumber subtract(ComplexNumber number) {
        return sum(new ComplexNumber(-number.getReal(),-number.getImaginary()));
        /*
        double real_result = getReal() - number.getReal();
        double imaginary_result = getImaginary() - number.getImaginary();
        return new ComplexNumbers(real_result, imaginary_result);
        */
    }

    /**
     * Método que faz a operação de multiplicação de dois números complexos, utiliza um objeto do tipo
     * ComplexNumber passado como parâmetro da função e retorna um novo objeto da mesma classe
     * @param number : objeto do tipo ComplexNumber, com atributo do tipo real e imaginário
     * @return : retorna uma referência para um novo objeto do tipo ComplexNumber
     */
    public ComplexNumber multiply(ComplexNumber number) {
        double real_result = getReal()*number.getReal() - getImaginary()*number.getImaginary();
        double imaginary_result = getReal()*number.getImaginary() + getImaginary()*number.getReal();
        return new ComplexNumber(real_result, imaginary_result);
    }

    /**
     * Método que faz a operação de divisão de dois números complexos, utiliza um objeto do tipo
     * ComplexNumber passado como parâmetro da função e retorna um novo objeto da mesma classe
     * @param number : objeto do tipo ComplexNumber, com atributo do tipo real e imaginário
     * @return : retorna uma referência para um novo objeto do tipo ComplexNumber
     */
    public ComplexNumber divide(ComplexNumber number) {
        double real_result = getReal()*number.getReal() + getImaginary()*number.getImaginary();
        real_result /= Math.pow(number.getReal(), 2) + Math.pow(number.getImaginary(),2);
        double imaginary_result = getImaginary()*number.getReal() - getReal()*number.getImaginary();
        imaginary_result /= Math.pow(number.getReal(), 2) + Math.pow(number.getImaginary(),2);
        return new ComplexNumber(real_result, imaginary_result);
    }
}