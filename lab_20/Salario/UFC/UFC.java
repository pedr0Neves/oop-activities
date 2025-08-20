package UFC;

import java.util.Map;
import java.util.TreeMap;
import java.util.Set;
import java.util.TreeSet;

class UFC {
    private Map<String, Funcionario> funcionarios = new TreeMap<>();
    public String toString() {
        String str = new String();
        Set<String> nomes = funcionarios.keySet();
        TreeSet<String> treeSet = new TreeSet<>(nomes);

        for(String imp : treeSet) { str += funcionarios.get(imp); }
        return str;
    }

    public Funcionario getFuncionario(String nome) { return funcionarios.get(nome); }

    public void addFuncionario(Funcionario funcionario) { funcionarios.put(funcionario.getNome(), funcionario); }

    public void rmFuncionario(String nome) { funcionarios.remove(nome); }

    //reparte o bonus para todos os funcionarios
    public void setBonus(int bonus) { 
        bonus /= funcionarios.size();

        Set<String> nomes = funcionarios.keySet();
        TreeSet<String> treeSet = new TreeSet<>(nomes);
        for(String imp : treeSet) { funcionarios.get(imp).setBonus(bonus); }
    }
}