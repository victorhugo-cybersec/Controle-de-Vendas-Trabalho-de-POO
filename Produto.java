public class Produto {
    private String nome;
    private static int ultimo_codigo = 0;
    private final int codigo;
    private int estoque;
    private int estoque_minimo;
    private double valor_venda;
    private double valor_compra;



    public Produto(int estoque, int estoque_minimo, String nome, int codigo){
            this.codigo = ultimo_codigo + 1;
            ultimo_codigo = this.codigo;
            this.codigo = codigo;
            this.estoque = estoque;
            this.estoque_minimo = estoque_minimo;
            this.nome = nome;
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
}


