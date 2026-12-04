
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

public class Sistema {

    private ArrayList<Produto> produtos = new ArrayList<>();
    private ArrayList<Venda> vendas = new ArrayList<>();
    private ArrayList<Cliente> clientes = new ArrayList<>();
    private static LocalDate data = LocalDate.now();
    private Gerenciador_de_Arquivos arquivos = new Gerenciador_de_Arquivos();

    public Sistema(Gerenciador_de_Arquivos arquivos, ArrayList<Object> produtos, ArrayList<Object> vendas, ArrayList<Object> clientes) throws IOException {

        this.arquivos = arquivos;

        if(produtos != null){

            ArrayList<Produto> novoprodutos = new ArrayList();

            for(Object p : produtos){

                Produto produto = (Produto) p;

                novoprodutos.add(produto);

            }

            this.produtos = novoprodutos;

        }

        if(vendas != null){

            ArrayList<Venda> novovendas = new ArrayList<>();

            for(Object v : vendas){

                Venda venda = (Venda) v;

                novovendas.add(venda);

            }

            this.vendas = novovendas;

        }

        if(clientes != null){

            ArrayList<Cliente> novoclientes = new ArrayList<>();

            for(Object c : clientes){

                Cliente cliente = (Cliente) c;

                novoclientes.add(cliente);

            }

            this.clientes = novoclientes;

        }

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

    public String get_produto_abaixo_estoque_min(){

        StringBuilder result = new StringBuilder();
        
        for (Produto p : this.produtos){
        
            if (p.get_estoque() < p.get_estoque_minimo()){
        
                result.append(p.get_codigo());
                result.append(" - ");
                result.append(p.get_nome());
                result.append("\n");
            }
        }
        
        return result.toString();
    
    }

}