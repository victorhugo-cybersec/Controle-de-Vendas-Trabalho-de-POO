public class Produto {
    
    private String nome;
    private static int ultimo_codigo = 0;
    private final int codigo;
    private int estoque;
    private int estoque_minimo;
    private double valor_venda;
    private double valor_compra;

    public Produto(int codigo, String nome, double valor_compra, double valor_venda, int estoque, int estoque_minimo){

            this.codigo = codigo;
            this.nome = nome;
            this.valor_compra = valor_compra;
            this.valor_venda = valor_venda;
            this.estoque = estoque;
            this.estoque_minimo = estoque_minimo;

    }

    public Produto(String nome, double valor_compra, double valor_venda, int estoque, int estoque_minimo){

            Produto.ultimo_codigo += 1;
            this.codigo = Produto.ultimo_codigo;
            this.nome = nome;
            this.valor_compra = valor_compra;
            this.valor_venda = valor_venda;
            this.estoque = estoque;
            this.estoque_minimo = estoque_minimo;

    }

    //getters

    public int get_codigo() {
        
        return this.codigo;

    }

    public String get_nome() {
        
        return this.nome;

    }

    public int get_estoque_minimo() {
        
        return this.estoque_minimo;

    }

    public int get_estoque() {
        
        return this.estoque;

    }

    public double valor_venda(){

        return this.valor_venda;

    }

    public double valor_compra(){

        return this.valor_compra;

    }

    //setters

    public void set_estoque_minimo(int estoque_minimo) {
        
        this.estoque_minimo = estoque_minimo;

    }

    public void set_estoque(int estoque) {
        
        this.estoque = estoque;

    }

    public void set_nome(String nome) {
        
        this.nome = nome;

    }

    public void set_ultimo_codigo(int ultimo_codigo){

        Produto.ultimo_codigo = ultimo_codigo;

    }

}


