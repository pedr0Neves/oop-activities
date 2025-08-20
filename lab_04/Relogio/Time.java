package Relogio;

class Time {
    private int hour = 0;
    private int minute = 0;
    private int second = 0;

    public int getHour() { return this.hour; }
    public int getMinute() { return this.minute; }
    public int getSecond() { return this.second; }

    //utilize os métodos set para atribuir valores aos atributos
    //para garantir que o valor dos atributos sejam válidos
    public Time(int hour, int minute, int second) {
        setHour(hour);
        setMinute(minute);
        setSecond(second);
    }

    //se for um valor válido, ou seja, de 0 até 23,
    //atribui o valor ao atributo hour, se não, atribua 0
    public void setHour(int hour) {
        if(hour >= 0 && hour < 24) {
            this.hour = hour;
            return;
        }
        this.hour = 0;
    }

    //se for um valor válido, ou seja, de 0 até 59,
    //atribui o valor ao atributo minute, se não, atribua 0
    public void setMinute(int minute) {
        if(minute >= 0 && minute < 60) {
            this.minute = minute;
            return;
        }
        if(minute == 60) {
            setHour(getHour() + 1);
        }
        this.minute = 0;
    }

    //se for um valor válido, ou seja, de 0 até 59,
    //atribui o valor ao atributo second, se não, atribua 0
    public void setSecond(int second) {
        if(second >= 0 && second < 60) {
            this.second = second;
            return;
        }
        if(second == 60) {
            setMinute(getMinute() + 1);
        }
        this.second = 0;
    }

    //avança o tempo em um segundo
    public void nextSecond() {
        setSecond(getSecond() + 1);
    }

    //você pode imprimir um inteiro forçando zeros a esquerda com o seguinte
    //comando em java String.format("%02d", valor)
    public String toString() {
        String str = String.format("%02d", getHour()) + ":";
        str += String.format("%02d",getMinute()) + ":";
        str += String.format("%02d", getSecond());
        return str;
    }
}