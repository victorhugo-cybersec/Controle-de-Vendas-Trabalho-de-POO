public class Cliente {

    private static int ultimo_codigo = 0;
    private final int codigo_cliente;
    private String nome;
    private String endereco;
    private String telefone;

    public Cliente(String nome, String endereco, String telefone) {

        ultimo_codigo++;
        this.codigo_cliente = ultimo_codigo;
        this.nome = nome;
        this.endereco = endereco;
        this.telefone = telefone;

    }

    public Cliente(String nome, String endereco, String telefone, int ultimo_codigo){

        this.codigo_cliente = ultimo_codigo + 1;
        this.ultimo_codigo = codigo_cliente;
        this.nome = nome;
        this.endereco = endereco;
        this.telefone = telefone;

    }
    
    // getters

    public int get_codigo_cliente(){

        return this.codigo_cliente;

    }

    public String get_nome(){

        return this.nome;

    }

    public String get_endereco(){

        return this.endereco;

    }

    public String get_telefone(){

        return this.telefone;

    }

    // setters

    public void set_nome(String nome){

        this.nome = nome;

    }

    public void set_endereco(String endereco){

        this.endereco = endereco;

    }

    public void set_telefone(String telefone){

        this.telefone = telefone;

    }

}