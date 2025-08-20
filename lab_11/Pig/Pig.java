package Pig;

class Pig {
    private String itens = "";
    private double value = 0;
    private int volume = 0;
    private int volumeMax;
    private boolean broken = false;

    //inicializa o volumeMax
    public Pig(int volumeMax) {
        this.volumeMax = volumeMax;
    }

    //se nao estiver quebrado e couber, adicione o value e o volume
    public boolean addCoin(Coin moeda) {
        if(!broken) {
            if(moeda.getVolume() + this.volume <= volumeMax) {
                this.volume += moeda.getVolume();
                this.value += moeda.getValue();
                return true;
            }
            System.out.println("nao cabe no porco");
            return false;
        }
        System.out.println("fail: porco ja esta quebrado");
        return false;
    }

    //se não estiver quebrado e couber, adicione no volume e na descrição
    public boolean addItem(Item item) {
        if(!broken) {
            if(item.getVolume() + this.volume <= volumeMax) {
                this.volume += item.getVolume();
                if(this.itens == "") {
                    this.itens += item.getDescription();
                }
                else {
                    this.itens += ", " + item.getDescription();
                }
                return true;
            }
            System.out.println("nao cabe no porco");
            return false;
        }
        System.out.println("fail: porco ja esta quebrado");
        return false;
    }

    //quebre o pig
    public boolean breakPig() {
        if (!broken) {
            broken = true;
            return broken;
        }
        System.out.println("fail: porco ja esta quebrado");
        return broken;
    }

    //se estiver quebrado, pegue e retorne o value
    public String getCoins() {
        if(broken) {
            return String.format("%.2f", value); //String.format("%.2f", )
        }
        System.out.println("Voce deve quebrar o cofre primeiro");
        return "";
    }

    //se estiver quebrado, pegue e retorno os itens
    public String getItens() {
        if(broken) {
            return itens;
        }
        System.out.println("Voce deve quebrar o cofre primeiro");
        return "";
    }

    public int getVolume() {
        return volume;
    }
    public int getVolumeMax() {
        return volumeMax;
    }

    public boolean isBroken() {
        if(broken) {
            return true;
        }
        return false;
    }

    //mostre o conteúdo do pig
    public String toString() {
        String str;
        if(!isBroken()) {
            str = "I:(" + itens + ") ";
            str += "M:" + String.format("%.2f", value) + " ";
            str += "V:" + volume + "/" + volumeMax + " ";
            str += "EQ:";
            str += "false";
        }
        else {
            str = "I:() M:0.00 V:0/"+ volumeMax +" EQ:true";
        }
        return str;
    }
}
