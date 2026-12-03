import java.util.ArrayList;
import java.util.Scanner;
public class Menu {
    Scanner input = new Scanner(System.in);
    public void imprime_menu(){
        System.out.println("Manuntencao de Arquivo de Produtos: 0");
        System.out.println("Manuntencao de Arquivo de Clientes: 1");
        System.out.println("Manuntencao de Arquivo de Vendas: 2");
        System.out.println("Realizar Consultas: 3");
        System.out.println("Encerrar Programa: 4");
         int escolha = input.nextInt();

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

        System.out.println("Cadastrar: 0");
        System.out.println("Consultar: 1");
        System.out.println("Excluir: 2");
        System.out.println("Alterar: 3");
         int escolha = input.nextInt();

        switch(escolha){
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
        }

    }

    public void imprime_submenu_consulta(){
        System.out.println("Numero de Vendas em Determinado Periodo: 0");
        System.out.println("Codigo e Descricao de Produtos com Estoque Abaixo: 1");
         int escolha = input.nextInt();
    switch(escolha){
        case 0:
            break;
        case 1:
            break;
    }
    }
}
