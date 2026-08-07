import java.util.HashSet;
import java.util.Set;

public class CadastroUsuarios {
    public static void main(String[] args) {
        Set<Pessoa> usuarios = new HashSet<>();
        usuarios.add(new Pessoa("Vinicius", 25));
        usuarios.add(new Pessoa("Pedro", 30));
        usuarios.add(new Pessoa("Gustavo", 50));
        usuarios.add(new Pessoa("Vinicius",25));
        usuarios.add(new Pessoa("Gustavo", 50));

        int quantidadePessoasAdd = 0;
        for (Pessoa usuariosAdd : usuarios){
            quantidadePessoasAdd++;
        }
        System.out.println("Foram adicionadas "+quantidadePessoasAdd+" pessoas");
        System.out.println(usuarios);

        System.out.println("Só "+quantidadePessoasAdd+" foram adicionadas, pois ao implemntar o HasCode na classe Pessoa,\n" +
                "é retornado os valores do objeto, os quais são comparados e, desse modo, \nimpedindo a repetição de objetos de mesmo valor ");

    }
}
