package Topic;

import java.util.List;
import java.util.ArrayList;

class Topic {
    /**
     * atríbutos privados da classe Topic
     */

    private List<Pass> normalSeats;
    private List<Pass> prioritySeats;

    /**
     * métodos da classe Topic
     */

    public Topic(int capacity, int qtdPriority) {
        prioritySeats = new ArrayList<Pass>(qtdPriority);
        normalSeats = new ArrayList<Pass>(capacity - qtdPriority);
        for(int i = 0; i < qtdPriority; i++) { prioritySeats.add(null); }
        for(int i = 0; i < capacity - qtdPriority; i++) { normalSeats.add(null); }
    }

    /**
     * métodos do tipo privado
     */

    /**
     * método no qual retorna a primeira posição disponível da fila escolhida
     * se não houver nenhum assento retornar -1
     * @param list lista no qual ira feita a busca, normal ou priority
     * @return o index do primeiro assento livre ou erro
     */
    private int findFirstFreePos(List<Pass> list) {
        for(int i = 0; i < list.size(); i++) {
            if(list.get(i) == null) { return i; }
        }
        return -1;
    }

    /**
     * método no qual retorna a posição do nome escolhido, se encontrado retorna o indice
     * caso contrário retorna -1
     * @param name nome a ser procurado na fila
     * @param list lista no qual irá ser feita a busca
     * @return o index do nome procurado ou erro
     */
    private int findByName(String name, List<Pass> list) {
        for(int i = 0; i < list.size(); i++) {
            if(list.get(i) != null) {
                if(list.get(i).getName().equals(name)) { return i; }
            }
        }
        return -1;
    } 

    /**
     * 
     * @param pass
     * @param list
     * @return
     */
    private boolean insertOnList(Pass pass, List<Pass> list) {
        if(findFirstFreePos(list) == -1) {
            return false;
        }
        list.set(findFirstFreePos(list), pass);
        return true;
    }

    /**
     * 
     * @param name
     * @param list
     * @return
     */
    private boolean removeFromList(String name, List<Pass> list) {
        if(findByName(name, list) == -1) {
            return false;
        }
        list.set(findByName(name, list), null);
        return true;
    }

    /**
     * métodos do tipo público
     */

    public boolean insert(Pass pass) {
        if((findByName(pass.getName(), normalSeats) != -1) || (findByName(pass.getName(), prioritySeats) != -1)) {
            System.out.println("fail: pass ja esta na topic");
            return false;
        }
        if(pass.isPriority()) {
            if(!insertOnList(pass, prioritySeats)) {
                if(!insertOnList(pass, normalSeats)) {
                    System.out.println("fail: topic lotada");
                }
            }
        }
        else {
            if(!insertOnList(pass, normalSeats)) {
                if(!insertOnList(pass, prioritySeats)) {
                    System.out.println("fail: topic lotada");
                }
            }
        }
        return true;
    }

    public boolean remove(String name) {
        if(!removeFromList(name, prioritySeats)) {
            if(!removeFromList(name, normalSeats)) {
                System.out.println("fail: pass nao esta na topic");
                return false;
            }
        }
        return true;
    }

    @Override
    public String toString() {
        String str = "[";
        for(int i = 0; i < prioritySeats.size(); i++) {
            str += "@";
            if(prioritySeats.get(i) != null) { str += prioritySeats.get(i); }
            str += " ";
        }
        for(int i = 0; i < normalSeats.size(); i++) {
            str += "=";
            if(normalSeats.get(i) != null) { str += normalSeats.get(i); }
            if(i != normalSeats.size()-1) {
                str += " ";
            }
        }
        str += "]";

        return str;
    }
}