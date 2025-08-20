class Lead {
    /*
    Atríbutos privados da classe
    */
    private float thickness;  //calibre
    private String hardness;  //dureza
    private int size;         //tamanho em mm

    /*
    */
    public Lead(float thickness, String hardness, int size) {
        this.thickness = thickness;
        this.hardness = hardness;
        this.size = size;
    }

    public String toString() {
        return "grafite: [" + getThickness() + ":" + getHardness() + ":" + getSize() + "]";
    }

    public float getThickness() {
        return this.thickness;
    }

    public String getHardness() {
        return this.hardness;
    }

    public int getSize() {
        return this.size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public int usagePerSheet() {
        if(this.hardness == "HB") {
            setSize(getSize() - 1);
        }
        else if(this.hardness == "2B") {
            setSize(getSize() - 2);
        }
        else if(this.hardness == "4B") {
            setSize(getSize() - 4);
        }
        else {
            setSize(getSize() - 6);
        }

        return getSize();
    }
}
