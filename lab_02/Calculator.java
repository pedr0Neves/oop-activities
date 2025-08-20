package Calculadora;

import java.text.*;

class Calculator {
    private int batteryMax;
    private int battery;
    private float display;

    /**
     * Inicia os atributos, battery e display começam com o zero.
     * @param batteryMax é definido pelo o usuário
     */
    Calculator(int batteryMax) {
        this.batteryMax = batteryMax;
        this.battery = 0;
        this.display = 0;
    }

    /**
     * Aumenta a bateria, porém não além do máximo.
     * @param value o valor a ser definido pelo usuário de bateria
     */
    void chargeBattery(int value) {
        if(battery < batteryMax) {
            this.battery += value;
            if(battery > batteryMax) {
                battery = batteryMax;
            }
        }
        else {
            System.out.println("Bateria totalmente carregada");
        }
    }

    /**
     * Tenta gastar uma unidade da bateria e emite um erro se não conseguir.
     */
    boolean useBattery() {
        if(battery == 0) {
            System.out.println("fail: bateria insuficiente");
            return false;
        }
        this.battery--;
        return true;
    }

    //Se conseguir gastar bateria, armazene a soma no atributo display.
    void sum(int a, int b) {
        if(useBattery()==true) {
            this.display = a + b;
        }
    }

    //Se conseguir gastar bateria e não for divisão por 0.
    void division(int num, int den) {
        if(useBattery()==true) {
            if(den==0) {
                System.out.println("fail: divisao por zero");
                return;
            }
            this.display = (float) num / den;
        }
    }

    //Retorna o conteúdo do display com duas casas decimais.
    @Override
    public String toString() {
        DecimalFormat form = new DecimalFormat("0.00");
        return "display = " + form.format(display) + ", battery = " + battery;
    }
}