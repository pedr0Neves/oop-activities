package Cinema;

import java.util.ArrayList;

class Sala {
    // atributos privados da classe Sala
    private ArrayList<Client> cadeiras;

    /**
     * 
     * @param capacity
     */
    public Sala(int capacity) {
        cadeiras = new ArrayList<>(capacity);
        for(int i = 0; i < cadeiras.size(); i++) {
            cadeiras.add();
        }
    }

    /**
     * 
     * @param Id
     */
    public void cancelar(String Id) {}

    /**
     * 
     * @param fone
     * @param id
     * @param ind
     * @return
     */
    public boolean resevar(String fone, String id, int ind) {}

    /**
     * 
     * @return
     */
    public ArrayList<Client> getCadeiras() {}

    @Override
    public String toString() {}
}