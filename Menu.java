import java.io.IOException;
import java.util.*;

public class Menu {
    private final Scanner input = new Scanner(System.in);
    private final Gerenciador_de_Arquivos gerenciador = new Gerenciador_de_Arquivos();

    private Sistema sistema;
    private static boolean running = false;


    public Menu() throws IOException {
        try {
            input.useLocale(Locale.US);
            running = true;
            sistema = new Sistema(gerenciador, gerenciador.criar_lista_por_arquivo("p"), gerenciador.criar_lista_por_arquivo("v"), gerenciador.criar_lista_por_arquivo("c"));
            imprime_menu();
        }catch(Exception e){
            throw e;
        }
    }

    private void imprime_menu(){
        System.out.println("Manuntencao de Arquivo de Produtos: 0");
        System.out.println("Manuntencao de Arquivo de Clientes: 1");
        System.out.println("Manuntencao de Arquivo de Vendas: 2");
        System.out.println("Realizar Consultas: 3");
        System.out.println("Encerrar Programa: 4");
        int escolha = input.nextInt();

        switch(escolha){
            case 0:
                System.out.println("Arquivo de Produtos:");
                imprime_submenu("Produto");
                break;
            case 1:
                System.out.println("Arquivo de Clientes:");
                imprime_submenu("Cliente");
                break;
            case 2:
                System.out.println("Arquivo de Vendas:");
                realizar_venda();
                break;
            case 3:
                System.out.println("Consultas:");
                imprime_submenu_consulta();
                break;
            case 4:
                System.out.println("========================");
                running = false;
                break;
            default:
                System.out.println("Opcao invalida");
                imprime_menu();
        }


    }


    private void imprime_submenu(String tipo_submenu){

        System.out.println("Cadastrar " + tipo_submenu + ": 0");
        System.out.println("Consultar " + tipo_submenu + ": 1");
        System.out.println("Excluir " + tipo_submenu + ": 2");
        System.out.println("Alterar " + tipo_submenu + ": 3");
        System.out.println("Voltar para Menu: 4");
        int escolha = input.nextInt();
        int codigo;
        switch(escolha){
            case 0:
                if (tipo_submenu.equals("Cliente"))
                    cadastrar_cliente();
                else if (tipo_submenu.equals("Produto"))
                    cadastrar_produto();
                break;
            case 1:
                System.out.println("Digite o codigo do " + tipo_submenu + ": ");
                codigo  = input.nextInt();

                if (tipo_submenu.equals("Cliente"))
                    imprime_dados_cliente(sistema.get_clientes().get(codigo));
                else if (tipo_submenu.equals("Produto"))
                    imprime_dados_produto(sistema.get_produtos().get(codigo));
                break;
            case 2:
                System.out.println("Digite o codigo do " + tipo_submenu + ": ");
                codigo = input.nextInt();
                //exclui
                break;
            case 3:
                System.out.println("Digite o codigo do " + tipo_submenu + ": ");
                codigo = input.nextInt();
                System.out.println("Digite o nome do " + tipo_submenu + ": ");
                String nome = input.next();
                break;
            case 4:
                imprime_menu();
                break;
        }

    }

    private void imprime_submenu_consulta(){
        System.out.println("Numero de Vendas em Determinado Periodo: 0");
        System.out.println("Codigo e Descricao de Produtos com Estoque Abaixo: 1");
        int escolha = input.nextInt();
        switch(escolha){
            case 0:
                System.out.println("Padrao de formatacao: dd/mm/YYYY");
                System.out.println("Digite a data Inicial: ");
                String data_inicio = input.next();
                System.out.println("Digite a data Final: ");
                String data_fim = input.next();
                System.out.println(sistema.get_num_vendas_em_periodo(data_inicio, data_fim));
                break;
            case 1:
                System.out.println(sistema.get_produto_abaixo_estoque_min());
                break;
        }
        imprime_menu();
    }

    private void imprime_dados_produto(Produto p){
        System.out.println(p.get_codigo());
        System.out.println(p.get_estoque());
        System.out.println(p.get_estoque_minimo());
    }

    private void imprime_dados_cliente(Cliente c){
        System.out.println(c.get_codigo());
        System.out.println(c.get_endereco());
        System.out.println(c.get_telefone());
        System.out.println(c.get_nome());
    }

    public void remove_cliente(int index){
        try {
            Cliente c = sistema.get_clientes().get(index);
            System.out.println("Removendo cliente " + c.get_nome());
            sistema.excluir_cliente(index);
        }catch(Exception e){
            imprime_menu();
        }
    }

    public void remove_produto(int index){
        try{
            Produto p =  sistema.get_produtos().get(index);
            System.out.println("Removendo produto " + p.get_nome());
            sistema.excluir_produto(index);}
        catch(Exception e){
            imprime_menu();
        }
    }

    public void cadastrar_produto(){
        try {
            System.out.println("Digite o nome do Produto: ");
            String nome = input.next();
            System.out.println("Digite o estoque do Produto: ");
            int estoque = input.nextInt();
            System.out.println("Digite o estoque minimo do Produto: ");
            int estoque_minimo = input.nextInt();
            System.out.println("Digite o Valor de Venda");
            double valor_venda = input.nextDouble();
            System.out.println("Digite o Valor de Compra");
            double valor_compra = input.nextDouble();

            sistema.cadastrar_novo_produto(nome, valor_compra, valor_venda, estoque, estoque_minimo);
            imprime_menu();
        }catch(Exception e) {
            imprime_menu();
        }
    }

    public void cadastrar_cliente(){
        try {
            System.out.println("Digite o nome do Produto: ");
            String nome = input.next();
            System.out.println("Digite o estoque do Produto: ");
            String telefone = input.next();
            System.out.println("Digite o estoque do Produto: ");
            String endereco = input.next();

            Cliente c = new Cliente(nome, endereco, telefone);
            sistema.cadastrar_novo_cliente(nome, telefone, endereco);
            imprime_menu();
        }catch(Exception e){

            imprime_menu();
        }
    }


    public void realizar_venda(){
        try {
            boolean venda_realizada = false;
            int codigo_cliente = -1;
            System.out.println("Codigo do Cliente: ");
            codigo_cliente = input.nextInt();
            ArrayList<Integer> codigos = new ArrayList<>();
            ArrayList<Integer> quantidades = new ArrayList<>();
            while (!venda_realizada) {
                codigos.add(pega_produtos());
                System.out.println("Quantidade: ");
                quantidades.add(input.nextInt());

                System.out.println("Adicionar outro produto?\nnao: 0\nsim: 1");
                int escolha = input.nextInt();
                switch (escolha) {
                    case 0:
                        venda_realizada = true;
                        break;
                    case 1:
                        break;
                    default:
                        System.out.println("Opcao inexistente cancelando venda");
                        imprime_menu();
                }
            }
            System.out.println("Data da Venda: ");
            String data_venda = input.next();

            System.out.println("Tipo da Venda: 0: A vista 1: Prazo");
            int escolha_tipo_venda = input.nextInt();
            String tipo_venda = escolha_tipo_venda == 0 ? "A vista" : "Prazo";

            String data_vencimento = data_venda;

            if (tipo_venda.equals("Prazo")) {
                System.out.println("Data de Vencimento: ");
                data_vencimento = input.next();
                codigo_cliente = -1;
            }

            sistema.efetuar_venda(data_venda, data_vencimento, tipo_venda, codigo_cliente, codigos, quantidades);
            imprime_menu();
        }catch(Exception e){
            imprime_menu();
        }

    }

    public int pega_produtos(){
        System.out.println("Qual produto: ");
        for (Produto p : sistema.get_produtos()){
            imprime_dados_produto(p);
        }
        return input.nextInt();
    }

}
