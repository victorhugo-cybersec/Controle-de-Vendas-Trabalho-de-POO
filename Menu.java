import java.util.ArrayList;
import java.util.Scanner;
public class Menu {
    Scanner input = new Scanner(System.in);
    public void imprime_menu(){
        int escolha = input.nextInt();
        System.out.println("Manuntencao de Arquivo de Produtos: 0");
        System.out.println("Manuntencao de Arquivo de Clientes: 1");
        System.out.println("Manuntencao de Arquivo de Vendas: 2");
        System.out.println("Realizar Consultas: 3");
        System.out.println("Encerrar Programa: 4");

        switch(escolha){
            case 0:
                System.out.println("Arquivo de Produtos:");
                imprime_submenu();
                break;
            case 1:
                System.out.println("Arquivo de Clientes:");
                imprime_submenu();
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                System.out.println("========================");
                break;

        }
    }


    public void imprime_submenu(){
        int escolha = input.nextInt();

        System.out.println("Cadastrar: 0");
        System.out.println("Consultar: 1");
        System.out.println("Excluir: 2");
        System.out.println("Alterar: 3");


        switch(escolha){
            case 0:
                break;
            case:
                break;
            case:
                break;
            case:
                break;
        }

    }

    public void imprime_submenu_consulta(){
        System.out.println("Cadastrar: 0");
        System.out.println("Consultar: 1");


    }
}
