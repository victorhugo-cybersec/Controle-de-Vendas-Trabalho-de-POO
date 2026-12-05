import java.util.ArrayList;

public class Venda {
    private static int ultimo_codigo = 0;
    private final int codigo;
    private String data_venda;
    private String data_vencimento;
    private String tipo_venda;
    private ArrayList<Interger> produtos;
    private ArrayList<Integer> quantidade_produto;
    private int codigo_cliente;

    Venda(String data_venda, String data_vencimento,String  tipo_venda, int codigo_cliente, ArrayList<Produto> produtos, ArrayList<Integer> quantidade_produto){
        this.codigo = ultimo_codigo + 1;
        ultimo_codigo = this.codigo;
        this.produtos = produtos;
        this.quantidade_produto = quantidade_produto;
        this.tipo_venda = tipo_venda;
        this.codigo_cliente = codigo_cliente;
    }

    Venda(){
        ultimo_codigo++;
        codigo = ultimo_codigo;
    }

    public void altera_estoque(){
        for (int i = 0; i < produtos.size(); i++){
        if (produtos.get(i).get_estoque_minimo() > quantidade_produto.get(i)){
            produtos.get(i).set_estoque(produtos.get(i).get_estoque() - quantidade_produto.get(i));
        }else{
            System.out.println("quantidade solicitada pelo produto de codigo" + produtos.get(i).get_codigo() + " esta indisponivel");
        }
        }
    }

    //setters
    public void set_data_venda(String data_venda) {
        this.data_venda = data_venda;
    }

    public void set_data_vencimento(String data_venda) {
        this.data_venda = data_venda;
    }

    public void set_tipo_venda(String tipo_venda){
        this.tipo_venda = tipo_venda;
    }


    //getters
    public ArrayList<Integer> get_quantidade_produto() {
        return quantidade_produto;
    }

    public ArrayList<Interger> get_produtos(){
        return produtos;
    }

    public int get_codigo(){
        return this.codigo;
    }

    public int get_codigo_cliente(){
        return this.codigo_cliente;
    }
    
    public String get_tipo_venda(){
        return this.tipo_venda;
    }

    public String get_data_venda(){
    return this.data_venda;
    }
    public String get_data_vencimento(){
    return this.data_vencimento;
    }
}
