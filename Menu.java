import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

public class Menu {
    private final Scanner input = new Scanner(System.in).useLocale(Locale.US);
    private final Gerenciador_de_Arquivos gerenciador = new Gerenciador_de_Arquivos();
    private final String padrao_de_data = "yyyy-MM-dd";
    private Sistema sistema;

    public Menu() throws IOException {
        try {
            sistema = new Sistema(
                gerenciador,
                gerenciador.criar_lista_por_arquivo("p"),
                gerenciador.criar_lista_por_arquivo("v"),
                gerenciador.criar_lista_por_arquivo("c")
            );
        } catch (IOException | RuntimeException e) {
            tratar_erro(e);
            return;
        }
        imprime_menu();
    }

    private int ler_inteiro() {
        int valor = input.nextInt();
        input.nextLine();
        return valor;
    }

    private double ler_double() {
        double valor = input.nextDouble();
        input.nextLine();
        return valor;
    }

    private void imprime_menu() {
        System.out.println("\n=== MENU PRINCIPAL ===");
        System.out.println("Manutencao de Arquivo de Produtos: 0");
        System.out.println("Manutencao de Arquivo de Clientes: 1");
        System.out.println("Manutencao de Arquivo de Vendas: 2");
        System.out.println("Realizar Consultas: 3");
        System.out.println("Encerrar Programa: 4");
        try {
            int escolha = ler_inteiro();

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
                    sistema.encerrar_programa();
                    System.out.println("Programa encerrado.");
                    System.out.println("========================");
                    break;
                default:
                    System.out.println("Opcao invalida");
                    imprime_menu();
                    break;
            }
        } catch (Exception e) {
            if (input.hasNextLine()) {
                input.nextLine();
            }
            tratar_erro(e);
            imprime_menu();
        }
    }

    private void imprime_submenu(String tipo_submenu) {
        System.out.println("\n--- Menu " + tipo_submenu + " ---");
        System.out.println("Cadastrar " + tipo_submenu + ": 0");
        System.out.println("Consultar " + tipo_submenu + ": 1");
        System.out.println("Excluir " + tipo_submenu + ": 2");
        System.out.println("Alterar " + tipo_submenu + ": 3");
        System.out.println("Voltar para Menu: 4");

        try {
            int escolha = ler_inteiro();
            int codigo;

            switch (escolha) {
                case 0:
                    if (tipo_submenu.equals("Cliente")) {
                        cadastrar_cliente();
                    } else if (tipo_submenu.equals("Produto")) {
                        cadastrar_produto();
                    }
                    break;
                case 1:
                    System.out.println("Digite o codigo do " + tipo_submenu + ": ");
                    codigo = ler_inteiro();

                    if (tipo_submenu.equals("Cliente")) {
                        Cliente c = sistema.consultar_cliente(codigo);
                        if (c == null) {
                            System.out.println("Cliente nao encontrado.");
                        } else {
                            imprime_dados_cliente(c);
                        }
                    } else if (tipo_submenu.equals("Produto")) {
                        Produto p = sistema.consultar_produto(codigo);
                        if (p == null) {
                            System.out.println("Produto nao encontrado.");
                        } else {
                            imprime_dados_produto(p);
                        }
                    }
                    imprime_submenu(tipo_submenu);
                    break;
                case 2:
                    System.out.println("Digite o codigo do " + tipo_submenu + ": ");
                    codigo = ler_inteiro();
                    if (tipo_submenu.equals("Cliente")) {
                        remove_cliente(codigo);
                    } else if (tipo_submenu.equals("Produto")) {
                        remove_produto(codigo);
                    }
                    imprime_submenu(tipo_submenu);
                    break;
                case 3:
                    if (tipo_submenu.equals("Cliente")) {
                        alterar_cliente();
                    } else if (tipo_submenu.equals("Produto")) {
                        alterar_produto();
                    }
                    break;
                case 4:
                    imprime_menu();
                    break;
                default:
                    System.out.println("Opcao invalida");
                    imprime_submenu(tipo_submenu);
                    break;
            }
        } catch (Exception e) {
            if (input.hasNextLine()) {
                input.nextLine();
            }
            tratar_erro(e);
            imprime_submenu(tipo_submenu);
        }
    }

    private void imprime_submenu_consulta() {
        try {
            System.out.println("\n--- Consultas ---");
            System.out.println("Numero de Vendas em Determinado Periodo: 0");
            System.out.println("Codigo e Descricao de Produtos com Estoque Abaixo: 1");
            System.out.println("Voltar para Menu: 2");
            int escolha = ler_inteiro();

            switch (escolha) {
                case 0:
                    System.out.println("Padrao de formatacao: " + padrao_de_data);

                    System.out.println("Digite a data Inicial (" + padrao_de_data + "): ");
                    String data_inicio = input.nextLine().trim();

                    System.out.println("Digite a data Final (" + padrao_de_data + "): ");
                    String data_fim = input.nextLine().trim();

                    int num = sistema.get_num_vendas_em_periodo(data_inicio, data_fim);
                    System.out.println("Numero de vendas nesse periodo: " + num);
                    imprime_submenu_consulta();
                    break;
                case 1:
                    String linha = sistema.get_produto_abaixo_estoque_min();
                    if (!linha.isEmpty()) {
                        System.out.println("Produtos abaixo do estoque:\n" + linha);
                    } else {
                        System.out.println("Nao tem produtos abaixo do estoque");
                    }
                    imprime_submenu_consulta();
                    break;
                case 2:
                    imprime_menu();
                    break;
                default:
                    System.out.println("Opcao Invalida");
                    imprime_submenu_consulta();
                    break;
            }
        } catch (Exception e) {
            if (input.hasNextLine()) {
                input.nextLine();
            }
            tratar_erro(e);
            imprime_submenu_consulta();
        }
    }

    private void imprime_dados_produto(Produto p) {
        if (p == null) return;

        StringBuilder string = new StringBuilder();
        string.append(p.get_codigo());
        string.append(" - ");
        string.append(p.get_nome());
        string.append(" - Compra: ");
        string.append(p.get_valor_compra());
        string.append(" - Venda: ");
        string.append(p.get_valor_venda());
        string.append(" - Estoque: ");
        string.append(p.get_estoque());
        string.append(" - Est. Min: ");
        string.append(p.get_estoque_minimo());

        System.out.println(string);
    }

    private void imprime_dados_cliente(Cliente c) {
        if (c == null) return;

        StringBuilder string = new StringBuilder();
        string.append(c.get_codigo());
        string.append(" - ");
        string.append(c.get_nome());
        string.append(" - ");
        string.append(c.get_endereco());
        string.append(" - ");
        string.append(c.get_telefone());

        System.out.println(string);
    }

    public void remove_cliente(int index) {
        try {
            Cliente c = sistema.consultar_cliente(index);
            if (c == null) {
                System.out.println("Cliente nao encontrado.");
                return;
            }
            System.out.println("Removendo cliente " + c.get_nome());
            sistema.excluir_cliente(index);
        } catch (Exception e) {
            tratar_erro(e);
        }
    }

    public void remove_produto(int index) {
        try {
            Produto p = sistema.consultar_produto(index);
            if (p == null) {
                System.out.println("Produto nao encontrado.");
                return;
            }
            System.out.println("Removendo produto " + p.get_nome());
            sistema.excluir_produto(index);
        } catch (Exception e) {
            tratar_erro(e);
        }
    }

    public void cadastrar_produto() {
        try {
            System.out.println("Digite o nome do Produto: ");
            String nome = input.nextLine();

            System.out.println("Digite o estoque do Produto: ");
            int estoque = ler_inteiro();

            System.out.println("Digite o estoque minimo do Produto: ");
            int estoque_minimo = ler_inteiro();

            System.out.println("Digite o Valor de Venda: ");
            double valor_venda = ler_double();

            System.out.println("Digite o Valor de Compra: ");
            double valor_compra = ler_double();

            sistema.cadastrar_novo_produto(nome, valor_compra, valor_venda, estoque, estoque_minimo);
            System.out.println("Produto cadastrado com sucesso!");
            imprime_submenu("Produto");
        } catch (Exception e) {
            if (input.hasNextLine()) {
                input.nextLine();
            }
            tratar_erro(e);
            imprime_submenu("Produto");
        }
    }

    public void cadastrar_cliente() {
        try {
            System.out.println("Digite o nome do Cliente: ");
            String nome = input.nextLine();

            System.out.println("Digite o telefone do Cliente: ");
            String telefone = input.nextLine();

            System.out.println("Digite o endereco do Cliente: ");
            String endereco = input.nextLine();

            sistema.cadastrar_novo_cliente(nome, endereco, telefone);
            imprime_submenu("Cliente");
        } catch (Exception e) {
            if (input.hasNextLine()) {
                input.nextLine();
            }
            tratar_erro(e);
            imprime_submenu("Cliente");
        }
    }

    public void realizar_venda() {
        try {
            boolean venda_concluida = false;

            System.out.println("Tipo da Venda\nA vista: 0\nPrazo: 1");
            int escolha_tipo_venda = ler_inteiro();
            int codigo_cliente = -1;
            String tipo_venda = "";

            DateTimeFormatter formato = DateTimeFormatter.ofPattern(padrao_de_data); // "yyyy-MM-dd"
            String data_hoje = LocalDate.now().format(formato);
            String data_venda = data_hoje;
            String data_vencimento = data_hoje;

            switch (escolha_tipo_venda) {
                case 0:
                    tipo_venda = "Vista";
                    data_venda = LocalDate.now().format(formato);
                    data_vencimento = data_venda;
                    break;
                case 1:
                    tipo_venda = "Prazo";
                    System.out.println("Codigo do Cliente: ");
                    codigo_cliente = ler_inteiro();

                    System.out.println("Data da Venda (formato " + padrao_de_data + "): ");
                    data_venda = input.nextLine().trim();

                    System.out.println("Data de Vencimento (formato " + padrao_de_data + "): ");
                    data_vencimento = input.nextLine().trim();
                    break;
                default:
                    System.out.println("Opcao inexistente. Cancelando venda...");
                    imprime_menu();
                    return;
            }

            ArrayList<Integer> codigos = new ArrayList<>();
            ArrayList<Integer> quantidades = new ArrayList<>();

            while (!venda_concluida) {
                int codigo_produto = pega_produtos();
                Produto produto_selecionado = sistema.consultar_produto(codigo_produto);

                if (produto_selecionado == null) {
                    System.out.println("Produto de codigo " + codigo_produto + " nao encontrado.");
                    continue;
                }

                boolean quantidade_valida = false;
                int quantidade = 0;

                while (!quantidade_valida) {
                    System.out.println("Quantidade (Estoque atual: " + produto_selecionado.get_estoque() + "): ");
                    quantidade = ler_inteiro();

                    if (quantidade <= 0) {
                        System.out.println("Quantidade deve ser maior que zero.");
                        continue;
                    }

                    if (sistema.verificar_estoque_produto(codigo_produto, quantidade)) {
                        quantidade_valida = true;
                    } else {
                        System.out.println("Estoque insuficiente para a quantidade solicitada.");
                        System.out.println("O que deseja fazer?");
                        System.out.println("0 - Inserir outra quantidade para este produto");
                        System.out.println("1 - Alterar o estoque deste produto agora");
                        System.out.println("2 - Voltar ao menu principal (cancelar venda)");

                        int acao = ler_inteiro();
                        if (acao == 0) {
                            // Continua no loop para inserir outra quantidade
                        } else if (acao == 1) {
                            System.out.println("Novo estoque do produto: ");
                            int novo_estoque = ler_inteiro();
                            sistema.alterar_produto(
                                produto_selecionado.get_codigo(),
                                produto_selecionado.get_nome(),
                                produto_selecionado.get_valor_compra(),
                                produto_selecionado.get_valor_venda(),
                                novo_estoque,
                                produto_selecionado.get_estoque_minimo()
                            );
                            produto_selecionado = sistema.consultar_produto(codigo_produto);
                            System.out.println("Estoque atualizado com sucesso!");
                        } else if (acao == 2) {
                            imprime_menu();
                            return;
                        } else {
                            System.out.println("Opcao invalida.");
                        }
                    }
                }

                codigos.add(codigo_produto);
                quantidades.add(quantidade);

                System.out.println("Adicionar outro produto?\nNao: 0\nSim: 1");
                int escolha = ler_inteiro();
                switch (escolha) {
                    case 0:
                        venda_concluida = true;
                        break;
                    case 1:
                        break;
                    default:
                        throw new IllegalArgumentException("Opcao inexistente. Venda cancelada");
                }
            }

            for (int i = 0; i < codigos.size(); i++) {
                sistema.altera_estoque_produtos(codigos.get(i), quantidades.get(i));
            }

            sistema.efetuar_venda(data_venda, data_vencimento, tipo_venda, codigo_cliente, codigos, quantidades);
            System.out.println("Venda efetuada com sucesso!");

            imprime_menu();
        } catch (Exception e) {
            if (input.hasNextLine()) {
                input.nextLine();
            }
            tratar_erro(e);
            imprime_menu();
        }
    }

    public int pega_produtos() {
        System.out.println("Qual produto (digite o codigo): ");
        for (Produto p : sistema.get_produtos()) {
            imprime_dados_produto(p);
        }
        return ler_inteiro();
    }

    public void alterar_cliente() {
        try {
            System.out.println("Codigo do Cliente: ");
            int codigo_cliente = ler_inteiro();

            Cliente existente = sistema.consultar_cliente(codigo_cliente);
            if (existente == null) {
                System.out.println("Cliente nao encontrado.");
                imprime_submenu("Cliente");
                return;
            }

            System.out.println("Nome do Cliente: ");
            String nome = input.nextLine();

            System.out.println("Endereco do Cliente: ");
            String endereco = input.nextLine();

            System.out.println("Telefone do Cliente: ");
            String telefone = input.nextLine();

            sistema.alterar_cliente(codigo_cliente, nome, endereco, telefone);
            System.out.println("Cliente alterado com sucesso!");
            imprime_submenu("Cliente");
        } catch (Exception e) {
            if (input.hasNextLine()) {
                input.nextLine();
            }
            tratar_erro(e);
            imprime_submenu("Cliente");
        }
    }

    public void alterar_produto() {
        try {
            System.out.println("Codigo do Produto: ");
            int codigo_produto = ler_inteiro();

            Produto existente = sistema.consultar_produto(codigo_produto);
            if (existente == null) {
                System.out.println("Produto nao encontrado.");
                imprime_submenu("Produto");
                return;
            }

            System.out.println("Nome do Produto: ");
            String nome = input.nextLine();

            System.out.println("Valor de Venda: ");
            double valor_venda = ler_double();

            System.out.println("Valor de Compra: ");
            double valor_compra = ler_double();

            System.out.println("Estoque do Produto: ");
            int estoque = ler_inteiro();

            System.out.println("Estoque minimo do Produto: ");
            int estoque_minimo = ler_inteiro();

            sistema.alterar_produto(codigo_produto, nome, valor_compra, valor_venda, estoque, estoque_minimo);
            System.out.println("Produto alterado com sucesso!");
            imprime_submenu("Produto");
        } catch (Exception e) {
            if (input.hasNextLine()) {
                input.nextLine();
            }
            tratar_erro(e);
            imprime_submenu("Produto");
        }
    }

    private void tratar_erro(Exception e) {
        if (e instanceof NumberFormatException) {
            System.out.println("Erro: valor numerico invalido.");
        } else if (e instanceof DateTimeParseException) {
            System.out.println("Erro: data invalida. Use o padrao " + padrao_de_data);
        } else if (e instanceof IllegalArgumentException || e instanceof IllegalStateException) {
            System.out.println("Erro: " + e.getMessage());
        } else if (e instanceof IOException) {
            System.out.println("Erro ao acessar os arquivos: " + e.getMessage());
        } else if (e instanceof InputMismatchException) {
            System.out.println("Erro: entrada invalida. Utilize . para numeros flutuantes");
        } else {
            System.out.println("Erro inesperado: " + e.getMessage());
        }
    }
}