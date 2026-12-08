    import java.io.IOException;
    import java.sql.SQLOutput;
    import java.time.format.DateTimeParseException;
    import java.util.*;

    public class Menu {
        private final Scanner input = new Scanner(System.in).useLocale(Locale.US);
        private final Gerenciador_de_Arquivos gerenciador = new Gerenciador_de_Arquivos();
        private final String padrao_de_data = "dd/MM/yyyy";
        private Sistema sistema;
        private static boolean running = false;


        public Menu() throws IOException {
            try {
                running = true;
                sistema = new Sistema(gerenciador, gerenciador.criar_lista_por_arquivo("p"), gerenciador.criar_lista_por_arquivo("v"), gerenciador.criar_lista_por_arquivo("c"));
            }catch(IOException | RuntimeException e){
                tratar_erro(e);
                return;
            }
            imprime_menu();
        }


        private void imprime_menu(){
            System.out.println("Manuntencao de Arquivo de Produtos: 0");
            System.out.println("Manuntencao de Arquivo de Clientes: 1");
            System.out.println("Manuntencao de Arquivo de Vendas: 2");
            System.out.println("Realizar Consultas: 3");
            System.out.println("Encerrar Programa: 4");
            try {
                int escolha = input.nextInt();

                switch (escolha) {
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
            }catch (Exception e){
                System.out.println(e.getMessage());
            }


        }


        private void imprime_submenu(String tipo_submenu){

            System.out.println("Cadastrar " + tipo_submenu + ": 0");
            System.out.println("Consultar " + tipo_submenu + ": 1");
            System.out.println("Excluir " + tipo_submenu + ": 2");
            System.out.println("Alterar " + tipo_submenu + ": 3");
            System.out.println("Voltar para Menu: 4");


            try {
                int escolha = input.nextInt();
                int codigo;
                switch (escolha) {
                    case 0:
                        if (tipo_submenu.equals("Cliente"))
                            cadastrar_cliente();
                        else if (tipo_submenu.equals("Produto"))
                            cadastrar_produto();
                        break;
                    case 1:
                        System.out.println("Digite o codigo do " + tipo_submenu + ": ");
                        codigo = input.nextInt();

                        if (tipo_submenu.equals("Cliente"))
                            imprime_dados_cliente(sistema.get_clientes().get(codigo));
                        else if (tipo_submenu.equals("Produto"))
                            imprime_dados_produto(sistema.get_produtos().get(codigo));
                        break;
                    case 2:
                        System.out.println("Digite o codigo do " + tipo_submenu + ": ");
                        codigo = input.nextInt();
                        if (tipo_submenu.equals("Cliente"))
                            sistema.excluir_cliente(codigo);
                        else if (tipo_submenu.equals("Produto"))
                            sistema.excluir_produto(codigo);
                        break;
                    case 3:
                        if (tipo_submenu.equals("Cliente"))
                            alterar_cliente();
                        else if (tipo_submenu.equals("Produto"))
                            alterar_produto();
                        break;
                    case 4:
                        imprime_menu();
                        break;
                    default:
                        imprime_menu();

                }
            }catch(Exception e){
                tratar_erro(e);
                imprime_menu();
            }

        }

        private void imprime_submenu_consulta(){
            try {
                System.out.println("Numero de Vendas em Determinado Periodo: 0");
                System.out.println("Codigo e Descricao de Produtos com Estoque Abaixo: 1");
                int escolha = input.nextInt();
                switch (escolha) {
                    case 0:
                        System.out.println("Padrao de formatacao: " + padrao_de_data);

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
            }catch(Exception e){
                tratar_erro(e);
                imprime_menu();
            }
        }

        private void imprime_dados_produto(Produto p){
            if (p == null) return;

            StringBuilder string = new StringBuilder();

            string.append(p.get_codigo());
            string.append("-");
            string.append(p.get_nome());
            string.append("-");
            string.append(p.get_valor_compra());
            string.append("-");
            string.append(p.get_valor_venda());
            string.append("-");
            string.append(p.get_estoque());
            string.append("-");
            string.append(p.get_estoque_minimo());

            System.out.println(string);
        }

        private void imprime_dados_cliente(Cliente c){
            if (c == null) return;

            StringBuilder string = new StringBuilder();

            string.append(c.get_codigo());
            string.append("-");
            string.append(c.get_nome());
            string.append("-");
            string.append(c.get_endereco());
            string.append("-");
            string.append(c.get_telefone());

            System.out.println(string);
        }

        public void remove_cliente(int index){
            try {
                Cliente c = sistema.get_clientes().get(index);
                System.out.println("Removendo cliente " + c.get_nome());
                sistema.excluir_cliente(index);
            }catch(Exception e){
                tratar_erro(e);
                imprime_menu();
            }
        }

        public void remove_produto(int index){
            try{
                Produto p =  sistema.get_produtos().get(index);
                System.out.println("Removendo produto " + p.get_nome());
                sistema.excluir_produto(index);}
            catch(Exception e){
                tratar_erro(e);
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
                tratar_erro(e);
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

                sistema.cadastrar_novo_cliente(nome, endereco, telefone);
                imprime_menu();

            }catch(Exception e){
                tratar_erro(e);
                imprime_menu();
            }
        }


        public void realizar_venda(){
            try {
                boolean venda_realizada = false;

                System.out.println("Tipo da Venda\nA vista: 0\nPrazo: 1");
                int escolha_tipo_venda = input.nextInt();
                int codigo_cliente = -1;
                String tipo_venda = "";

                System.out.println("Padrao de formatacao: " + padrao_de_data);

                System.out.println("Data da Venda: ");
                String data_venda = input.next();

                String data_vencimento = data_venda;

                switch(escolha_tipo_venda){
                    case 0:
                        tipo_venda = "Vista";
                        break;
                    case 1:
                        tipo_venda = "Prazo";
                        System.out.println("Codigo do Cliente: ");
                        codigo_cliente = input.nextInt();

                        System.out.println("Data de Vencimento: ");
                        data_vencimento = input.next();
                        break;
                    default:
                        System.out.println("Opcao inexistente cancelando venda");
                        imprime_menu();
                }


                ArrayList<Integer> codigos = new ArrayList<>();
                ArrayList<Integer> quantidades = new ArrayList<>();


                int index = 0;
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
                    index++;
                }
                sistema.efetuar_venda(data_venda, data_vencimento, tipo_venda, codigo_cliente, codigos, quantidades);

                imprime_menu();

            }catch(Exception e){
                tratar_erro(e);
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


        public void alterar_cliente(){
            try {
                System.out.println("Codigo do Cliente: ");
                int codigo_cliente = input.nextInt();

                input.nextLine();

                System.out.println("Nome do Cliente: ");
                String nome = input.nextLine();

                System.out.println("Endereço do Cliente: ");
                String endereco = input.nextLine();

                System.out.println("Telefone do Cliente: ");
                String telefone = input.nextLine();

                sistema.alterar_cliente(codigo_cliente, nome, endereco, telefone);
                imprime_menu();
            }catch(Exception e){
                tratar_erro(e);
                imprime_menu();
            }
        }

        public void alterar_produto(){
            try {
                System.out.println("Codigo do Produto: ");
                int codigo_cliente = input.nextInt();

                System.out.println("Nome do Produto: ");
                String nome = input.next();

                System.out.println("Valor de Venda");
                double valor_venda = input.nextDouble();

                System.out.println("Valor de Compra");
                double valor_compra = input.nextDouble();

                System.out.println("Estoque do Produto");
                int estoque = input.nextInt();

                System.out.println("Estoque minimo do Produto");
                int estoque_minimo = input.nextInt();

                sistema.alterar_produto(codigo_cliente, nome, valor_compra, valor_venda, estoque, estoque_minimo);
                imprime_menu();
            }catch (Exception e){
                tratar_erro(e);
                imprime_menu();
            }
        }

        private void tratar_erro(Exception e){
            if (e instanceof NumberFormatException) {
                System.out.println("Erro: valor numerico invalido.");
            } else if (e instanceof DateTimeParseException) {
                System.out.println("Erro: data invalida. Use o padrao " + padrao_de_data);
            } else if (e instanceof IllegalArgumentException || e instanceof IllegalStateException) {
                System.out.println("Erro: " + e.getMessage());
            } else if (e instanceof IOException) {
                System.out.println("Erro ao acessar os arquivos: " + e.getMessage());
            } else {
                System.out.println("Erro inesperado: " + e.getMessage());
            }

        }
    }
