
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;

public class Sistema {

    private ArrayList<Produto> produtos = new ArrayList<>();
    private ArrayList<Venda> vendas = new ArrayList<>();
    private ArrayList<Cliente> clientes = new ArrayList<>();
    private Gerenciador_de_Arquivos arquivos = new Gerenciador_de_Arquivos();

    public Sistema(Gerenciador_de_Arquivos arquivos, ArrayList<Object> produtos, ArrayList<Object> vendas, ArrayList<Object> clientes) throws IOException {

        this.arquivos = arquivos;

        if(produtos != null){

            ArrayList<Produto> novoprodutos = new ArrayList<>();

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
    
    // consulta

    public LocalDate get_data_formatada(String data){

        int[] data_int = new int[data.split("-").length];

        for(int i = 0; i < data.split("-").length; i++){

            data_int[i] = Integer.parseInt(data.split("-")[i].trim());

        }

        LocalDate data_resultado = LocalDate.of(data_int[0], data_int[1], data_int[2]);

        return data_resultado;

    }

    public int get_num_vendas_em_periodo(String data_inicial, String data_final) {
        int result = 0;

        LocalDate data_i = get_data_formatada(data_inicial);
        LocalDate data_f = get_data_formatada(data_final);

        for (Venda v : this.vendas) {
            if (v == null) {
                continue;
            }

            try {
                LocalDate venda_inicial = get_data_formatada(v.get_data_venda());
                LocalDate venda_final = get_data_formatada(v.get_data_vencimento());

                if (!venda_inicial.isBefore(data_i) && !venda_final.isAfter(data_f)) {
                    result += 1;
                }
            } catch (Exception e) {
                System.out.println("Aviso: venda de codigo " + v.get_codigo() + " ignorada por data invalida (" + e.getMessage() + ").");
            }
        }

        return result;
    }

    public String get_produto_abaixo_estoque_min(){

        StringBuilder result = new StringBuilder();
        
        for (Produto p : this.produtos){
        
            if (p != null && p.get_estoque() < p.get_estoque_minimo()){
        
                result.append(p.get_codigo());
                result.append(" - ");
                result.append(p.get_nome());
                result.append("\n");
            }
        }
        
        return result.toString();
    
    }

    // seção de produtos

    public void cadastrar_novo_produto(String nome, double valor_compra, double valor_venda, int estoque, int estoque_minimo) throws IOException {

        try {

            Produto p = new Produto(nome, valor_compra, valor_venda, estoque, estoque_minimo);

            while (this.produtos.size() <= p.get_codigo()) {

                produtos.add(null);

            }

            this.produtos.set(p.get_codigo(), p);

            String linha_montada = this.arquivos.montar_linha(p.get_tudo());

            this.arquivos.adicionar_linha("p", linha_montada);

        } catch (IOException e){

            throw e;

        }

    }

    public Produto consultar_produto(int codigo_produto){

        return this.produtos.get(codigo_produto);

    }

    public void excluir_produto(int codigo_produto) throws IOException{

        try{

            boolean sem_vendas = true;

            for(Venda v : this.vendas){

                for(int i = 0; i < v.get_codigos_produtos().size(); i++){

                    if(v.get_codigos_produtos().get(i) == codigo_produto){

                        sem_vendas = false;

                    }

                }

            }

            if(sem_vendas){

                this.arquivos.deletar_linha("p", this.arquivos.montar_linha(this.produtos.get(codigo_produto).get_tudo()));

                this.produtos.set(codigo_produto, null);

                System.out.println("Produto excluído com sucesso!");

            } else {

                System.out.println("Produto não foi excluído: Vendas vinculadas ao produto.");

            }

            

        } catch(IOException e){

            throw e;

        }

    }

    public void alterar_produto(int codigo_produto, String nome, double valor_compra, double valor_venda, int estoque, int estoque_minimo) throws IOException {

        try {

            Produto p = new Produto(codigo_produto, nome, valor_compra, valor_venda, estoque, estoque_minimo);

            this.arquivos.substituir_linha("p", this.arquivos.montar_linha(this.produtos.get(codigo_produto).get_tudo()), this.arquivos.montar_linha(p.get_tudo()));

            this.produtos.set(codigo_produto, p);
            
        } catch(IOException e) {
        
            throw e;
        
        }

    }

    // seção de clientes

    public void cadastrar_novo_cliente(String nome, String endereco, String telefone) throws IOException {

        try {

            Cliente c = new Cliente(nome, endereco, telefone);

            while (this.clientes.size() <= c.get_codigo()) {

                this.clientes.add(null);

            }

            this.clientes.set(c.get_codigo(), c);

            String linha_montada = this.arquivos.montar_linha(c.get_tudo());

            this.arquivos.adicionar_linha("c", linha_montada);

            System.out.println("Cliente cadastrado com sucesso!");
            
        } catch(IOException e) {

            throw e;

        }

    }

    public Cliente consultar_cliente(int codigo_cliente){

        return this.clientes.get(codigo_cliente);

    }

    public void excluir_cliente(int codigo_cliente) throws IOException {

        try {

            boolean sem_vendas = true;

            for(Venda v : this.vendas){

                if(v.get_codigo() == codigo_cliente){

                    sem_vendas = false;

                }

            }

            if(sem_vendas){

                this.arquivos.deletar_linha("c", this.arquivos.montar_linha(this.clientes.get(codigo_cliente).get_tudo()));

                this.clientes.set(codigo_cliente, null);

                System.out.println("Cliente excluído com sucesso!");
                
            } else {

                System.out.println("Cliente não pode ser excluído: Vendas vinculadas ao cliente.");

            }

        } catch (IOException e) {

            throw e;

        }

    }

    public void alterar_cliente(int codigo_cliente, String nome, String endereco, String telefone) throws IOException{

        try {

            Cliente c = new Cliente(codigo_cliente, nome, endereco, telefone);

            this.arquivos.substituir_linha("c", this.arquivos.montar_linha(this.clientes.get(codigo_cliente).get_tudo()), this.arquivos.montar_linha(c.get_tudo()));

            this.clientes.set(codigo_cliente, c);
            
        } catch (IOException e) {
        
            throw e;
            
        }

    }

    // seção de vendas

    public boolean verificar_estoque_produto(int codigo_produto, int quantidade){

        for (int i = 0; i < this.produtos.size(); i++){


            if(this.produtos.get(i) != null){

                if(this.produtos.get(i).get_codigo() == codigo_produto){

                    int estoque = this.produtos.get(i).get_estoque();

                    return (estoque - quantidade) >= 0;

                }

            }

        }

        return false;

    }

    public void altera_estoque_produtos(int codigo_produto, int quantidade) throws IOException{

        for (int i = 0; i < this.produtos.size(); i++){

            try {
                if(this.produtos.get(i) != null){

                if(this.produtos.get(i).get_codigo() == codigo_produto){

                    int estoque = this.produtos.get(i).get_estoque();

                    if((estoque - quantidade) >= 0){

                        Produto temp = this.produtos.get(i);

                        this.produtos.get(i).set_estoque(estoque - quantidade);

                        this.arquivos.substituir_linha("p", this.arquivos.montar_linha(temp.get_tudo()), this.arquivos.montar_linha(this.produtos.get(i).get_tudo()));

                    
                    } else {
                    
                        System.out.println("quantidade solicitada pelo produto de código" + this.produtos.get(i).get_codigo() + " está indisponível.");

                        
                    }

                }

                }
            
            } catch(IOException e){

                throw e;

            }

        }

        System.out.println("produto de código " + codigo_produto + " não pode ser vendido");

    }

    public void efetuar_venda(String data_venda, String data_vencimento, String tipo_venda, int codigo_cliente, ArrayList<Integer> codigos_produtos, ArrayList<Integer> quantidade_produtos) throws IOException{

        try{

            Venda v;

            if(tipo_venda.equals("Vista")){

                v = new Venda(data_venda, data_venda, tipo_venda, -1, codigos_produtos, quantidade_produtos);
            
            } else {

                v = new Venda(data_venda, data_vencimento, tipo_venda, codigo_cliente, codigos_produtos, quantidade_produtos);

            }

            this.arquivos.adicionar_linha("v", this.arquivos.montar_linha(v.get_tudo()));

            while (this.vendas.size() <= v.get_codigo()) {

                this.vendas.add(null);

            }

            this.vendas.set(v.get_codigo(), v);


            for(int i = 0; i < codigos_produtos.size(); i++){

                ArrayList<Object> item_vendas = new ArrayList<>();

                item_vendas.add(v.get_codigo());
                item_vendas.add(codigos_produtos.get(i));
                item_vendas.add(quantidade_produtos.get(i));
                item_vendas.add(quantidade_produtos.get(i) * produtos.get(codigos_produtos.get(i)).get_valor_venda());

                this.arquivos.adicionar_linha("i", this.arquivos.montar_linha(item_vendas));

            }

        } catch (IOException e){
            
            throw e;

        }

    }

    public void encerrar_programa() throws IOException{

        try{

            Files.writeString(Path.of(arquivos.caminho_por_tipo_de_classe("codigos")), Cliente.ultimo_codigo + ";;" + Produto.ultimo_codigo + ";;" + Venda.ultimo_codigo);
        
        } catch (IOException e) {

            throw e;

        }

    }

}