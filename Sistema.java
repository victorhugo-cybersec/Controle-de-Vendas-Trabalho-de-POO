
import java.util.ArrayList;
import java.time.LocalDate;

public class Sistema {

    private static String arquivo_vendas = "./arquivos/vendas.txt";
    private static String arquivo_cliente = "./arquivos/cliente.txt";
    private static String arquivo_item_de_vendas = "./arquivos/item_de_vendas.txt";
    private static String arquivo_produtos = "./arquivos/produtos.txt";
    private ArrayList<Produto> produtos = new ArrayList<>();
    private ArrayList<Venda> vendas = new ArrayList<>();
    private ArrayList<Cliente> clientes = new ArrayList<>();
    private static LocalDate data = LocalDate.now();

    // getters

    public String get_arquivo_vendas(){

        return this.arquivo_vendas;

    }

    public String get_arquivo_cliente(){

        return this.arquivo_cliente;

    }

    public String get_arquivo_item_de_vendas(){

        return this.arquivo_vendas;

    }

    public String get_arquivo_produtos(){

        return this.arquivo_produtos;

    }

    public ArrayList<Produto> get_produtos(){

        return this.produtos;

    }

    public ArrayList<Venda> get_vendas(){

        return this.vendas;

    }

    public ArrayList<Cliente> get_clientes(){

        return this.clientes;

    }

    public LocalDate get_data(){

        return this.data;

    }
    
    // métodos

}