import java.util.ArrayList;

public class Venda {
    
    public static int ultimo_codigo = 0;
    private final Integer codigo;
    private String data_venda;
    private String data_vencimento;
    private String tipo_venda;
    private final ArrayList<Integer> codigos_produtos;
    private final ArrayList<Integer> quantidade_produtos;
    private final int codigo_cliente;

    public Venda (int codigo, String data_venda, String data_vencimento, String tipo_venda, int codigo_cliente, ArrayList<Integer> codigos_produtos, ArrayList<Integer> quantidade_produtos){
        this.codigo = codigo;
        this.data_venda = data_venda;
        this.data_vencimento = data_vencimento;
        this.codigos_produtos = codigos_produtos;
        this.quantidade_produtos = quantidade_produtos;
        this.tipo_venda = tipo_venda;
        this.codigo_cliente = codigo_cliente;
    }

    public Venda (String data_venda, String data_vencimento, String tipo_venda, int codigo_cliente, ArrayList<Integer> codigos_produtos, ArrayList<Integer> quantidade_produtos){
        Venda.ultimo_codigo += 1;
        this.codigo = Venda.ultimo_codigo;
        this.data_venda = data_venda;
        this.data_vencimento = data_vencimento;
        this.tipo_venda = tipo_venda;
        this.codigo_cliente = codigo_cliente;
        this.codigos_produtos = codigos_produtos;
        this.quantidade_produtos = quantidade_produtos;
    }

    // setters

    public void set_data_venda(String data_venda) {
        this.data_venda = data_venda;
    }

    public void set_data_vencimento(String data_vencimento) {
        this.data_vencimento = data_vencimento;
    }

    public void set_tipo_venda(String tipo_venda){
        this.tipo_venda = tipo_venda;
    }
    
    public void set_ultimo_codigo(int ultimo_codigo){

        Venda.ultimo_codigo = ultimo_codigo;

    }

    // getters

    public ArrayList<Integer> get_quantidade_produtos() {
    
        return this.quantidade_produtos;
    
    }

    public ArrayList<Integer> get_codigos_produtos(){
    
        return this.codigos_produtos;
    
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

    public ArrayList<Object> get_tudo(){

        ArrayList<Object> resultado = new ArrayList<>();

        resultado.add(this.codigo);
        resultado.add(this.data_venda);
        resultado.add(this.data_vencimento);
        resultado.add(this.tipo_venda);
        resultado.add(this.codigo_cliente);
        resultado.add(this.codigos_produtos);
        resultado.add(this.quantidade_produtos);
        
        return resultado;

    }

}
