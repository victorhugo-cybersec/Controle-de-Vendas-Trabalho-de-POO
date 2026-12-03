
import java.time.LocalDate;
import java.util.ArrayList;

public class Sistema {

    private ArrayList<Produto> produtos = new ArrayList<>();
    private ArrayList<Venda> vendas = new ArrayList<>();
    private ArrayList<Cliente> clientes = new ArrayList<>();
    private static LocalDate data = LocalDate.now();
    private Gerenciador_de_Arquivos arquivos = new Gerenciador_de_Arquivos();

    public Sistema(ArrayList<Produto> produtos, ArrayList<Venda> vendas, ArrayList<Cliente> clientes){

        this.produtos = produtos;
        this.vendas = vendas;
        this.clientes = clientes;

    }

    // getters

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
    
    // consulta

    public int n_vendas_num_periodo(){

        this.arquivos.

    }

}