class Pencil {
    /*
    Atríbutos privados da classe
    */
    private float thickness;
    private Lead tip;

    /*
    */
    public Pencil(float thickness) {
        this.thickness = thickness;
        tip = null;
    }

    public String toString() {
        return "Calibre: " + thickness + ", grafite:" + tip;
    }

    public float getThickness() {
        return thickness;
    }

    public boolean hasGrafite() {
        if(this.tip != null) {
            return false;
        }
        return true;
    }

    public boolean insert(Lead grafite) {
        if(!hasGrafite()){
            System.out.println("fail: ja existe grafite");
            return false;
        } 
        if(grafite.getThickness() != this.thickness){
            System.out.println("fail: calibre incompatível");
            return false;
        }
        this.tip = grafite;
        return true;
    }

    public Lead remove() {
        if(tip != null){
            Lead aux = this.tip;
            this.tip = null;
            return aux;
        } 
        System.out.println("fail: nao existe grafite");
        return null;
    }

    public void writePage() {
        if(tip == null){
            System.out.println("fail: nao existe grafite");
            return;
        }
        if(this.tip.getSize() <= 10){
            System.out.println("warning: grafite acabou");
            return;
        }
        if(this.tip.usagePerSheet() == 10) System.out.println("warning: grafite acabou");
    }
}