import java.util.Scanner;
import java.util.*;
import java.util.List;
import java.util.LinkedList;

public class AgendaContatos {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.println("\n Escreva 5 usuarios aqui: ");
        String nome1;
        String nome2;
        String nome3;
        String nome4;
        String nome5;
        
        System.out.println("\n Escreva o 1 usuario: ");  //Aqui eu escrevo o 1 usuario
        nome1 = input.nextLine();
        
        System.out.println("\n Escreva o 2 usuario: "); //Aqui eu escrevo o 2 usuario
        nome2 = input.nextLine();
        
        System.out.println("\n Escreva o 3 usuario: "); //Aqui eu escrevo o 3 usuario 
        nome3 = input.nextLine();
        
        System.out.println("\n Escreva o 4 usuario: "); //Aqui eu escrevo o 4 usuario
        nome4 = input.nextLine();
        
        System.out.println("\n Escreva o 5 usuario: "); //Aqui eu escrevo o 5 usuario
        nome5 = input.nextLine();
    
        LinkedList<String> usuario = new LinkedList<>();

        usuario.addFirst(nome1);  // Vai Exibir o 1 usuario primeiro
        usuario.addLast(nome2);   // Vai Exibir o 2 usuario primeiro
        usuario.addLast(nome3);   // Vai Exibir o 3 usuario primeiro
        usuario.addLast(nome4);   // Vai Exibir o 4 usuario primeiro
        usuario.addLast(nome5);   // Vai Exibir o 5 usuario primeiro
        

        System.out.println("Todos os contatos da Lista: " + usuario); // Vai mostrar a ordemo dos usuarios

        System.out.println("Escreva o nome do Usuario que deseja busca: ");  // Aqui vou Buscar o usuario
        String buscarNome = input.nextLine();

        if(usuario.contains(buscarNome)){
            System.out.println("Nome encontrado: " + buscarNome);
        } else {
            System.out.println("Usuario nao Encontrado!");
        }

        System.out.println("Escreva um usuario para remover na sua Lista"); // Aqui vou remover o usuario
        String removerUsuario = input.nextLine();

        usuario.remove(removerUsuario);

        System.out.println("Nova lista de Usuario: " + usuario); // Aqui vai mostrar os usuario que restaram
    }
}
