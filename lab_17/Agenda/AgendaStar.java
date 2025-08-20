package Agenda;

import java.util.List;
import java.util.ArrayList;

class AgendaStar extends Agenda {
    /**
     * SE o contato existir e for do tipo ContatoStar altere o atributo star dele
     * @param name nome do contato a ser modificado caso ele exista
     * @param value valor star a ser atríbuido
     */
    public void star(String name, boolean value){
        List<Contact> contatos = super.getContacts();
        boolean encontrou = false;
        for(int i=0; i<contatos.size(); ++i){
            Contact contato = contatos.get(i);
            if(contato.getName().equals(name)){
                encontrou = true;
                if(value == true){
                    contato.prefix = "@";    
                    break;
                }
                else{    
                    contato.prefix = "-";
                    break;
                }
            }
        }   
        if(!encontrou) System.out.println("fail: contato " + name + " nao existe");
    }
    
    /**
     * filtre em uma nova lista apenas os contatos que forem do tipo ContatoStar e que estão favoritados
     * @return lista de contatos com ponto star
     */
    public List<Contact> getStarred(){
        List<Contact> contatos = super.getContacts();
        List<Contact> favoritos = new ArrayList<Contact>();
        for(int i=0; i<contatos.size(); i++){  
            if( contatos.get(i).prefix.equals("@")) favoritos.add(contatos.get(i));
        }
        return favoritos;
    }
}
