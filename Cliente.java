import java.util.ArrayList;

public class Cliente {

    private static int ultimo_codigo = 0;
    private final int codigo;
    private String nome;
    private String endereco;
    private String telefone;

    public Cliente(int codigo, String nome, String endereco, String telefone){

        this.codigo = codigo;
        this.nome = nome;
        this.endereco = endereco;
        this.telefone = telefone;

    }

    public Cliente(String nome, String endereco, String telefone){

        Cliente.ultimo_codigo += 1;
        this.codigo = Cliente.ultimo_codigo;
        this.nome = nome;
        this.endereco = endereco;
        this.telefone = telefone;

    }
    
    // getters

    public int get_codigo(){

        return this.codigo;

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

    public ArrayList<Object> get_tudo(){

        ArrayList<Object> resultado = new ArrayList<>();

        resultado.add(this.codigo);
        resultado.add(this.nome);
        resultado.add(this.endereco);
        resultado.add(this.telefone);

        return resultado;

    }

    // setters

    public void set_ultimo_codigo(int ultimo_codigo){

        Cliente.ultimo_codigo = ultimo_codigo;

    }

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