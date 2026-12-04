import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.*;
import java.util.ArrayList;

// o padrão de divisor para as linhas dos arquivos vai ser ";;".

public class Gerenciador_de_Arquivos {

    // caminho dos arquivos

    private final String arquivo_vendas = "./arquivos/vendas.txt";
    private final String arquivo_cliente = "./arquivos/cliente.txt";
    private final String arquivo_item_de_vendas = "./arquivos/item_de_vendas.txt";
    private final String arquivo_produtos = "./arquivos/produtos.txt";

    // para recuperar o "último_código" das classes.
    private final String arquivo_codigos = "./arquivos/codigos.txt";

    // caminho para arquivos temporários (para deletar/substituir linhas) (só é backend, evitar criação desse/nesse arquivo)

    private final String arquivo_vendas_temp = "./arquivos/vendas_temp.txt";
    private final String arquivo_cliente_temp = "./arquivos/cliente_temp.txt";
    private final String arquivo_item_de_vendas_temp = "./arquivos/item_de_vendas_temp.txt";
    private final String arquivo_produtos_temp = "./arquivos/produtos_temp.txt";

    // getters

    public String caminho_por_tipo_de_classe(String tipo_classe) throws IOException {

        switch(tipo_classe){

            case "v" -> {

                return this.arquivo_vendas;
            
            }

            case "vt" -> {

                return this.arquivo_vendas_temp;

            }

            case "c" -> {
            
                return this.arquivo_cliente;
            
            }

            case "ct" -> {

                return this.arquivo_cliente_temp;

            }

            case "i" -> {
            
                return this.arquivo_item_de_vendas;
            
            }

            case "it" -> {

                return this.arquivo_item_de_vendas_temp;

            }

            case "p" -> {
            
                return this.arquivo_produtos;
            
            }

            case "pt" -> {

                return this.arquivo_produtos_temp;

            }

            case "codigos" -> {

                return this.arquivo_codigos;

            }

            default -> throw new IOException("Esse caminho do arquivo não existe."); // esse estilo de switch, foi o vscode que recomendou, não coloquei em IA.

        }

    }

    // sessão de interação com os arquivos

    // preparar linhas

    public String montar_linha(ArrayList<String> linha){

        String linha_em_string = String.join(";;", linha);

        return linha_em_string;

    }

    // enviar linhas

    public void adicionar_linha(String tipo_classe, String linha) throws IOException {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(this.caminho_por_tipo_de_classe(tipo_classe), true))) {

            writer.write(linha);
            writer.newLine();

        } catch(IOException e){

            throw e;

        }

    }

    public void substituir_linha(String tipo_classe, String linha_a_substituir, String nova_linha) throws IOException {

        try (
            
        BufferedReader reader = Files.newBufferedReader(Path.of(caminho_por_tipo_de_classe(tipo_classe))); 

        BufferedWriter writer = Files.newBufferedWriter(Path.of(caminho_por_tipo_de_classe(tipo_classe + "t"))))
        
        {

            String linha_atual;

            while ((linha_atual = reader.readLine()) != null) {

                if(linha_atual.equals(linha_a_substituir)) {

                    if (nova_linha != null && !nova_linha.isEmpty()) {

                        writer.write(nova_linha);
                        writer.newLine();
                    
                    }

                } else {

                    writer.write(linha_atual);
                    writer.newLine();

                }

            }
            
        } catch(IOException e){

            Files.deleteIfExists(Path.of(caminho_por_tipo_de_classe(tipo_classe + "t")));
            throw e;

        }

        try {

            Files.move(Path.of(caminho_por_tipo_de_classe(tipo_classe + "t")), Path.of(caminho_por_tipo_de_classe(tipo_classe)), StandardCopyOption.REPLACE_EXISTING);

        } catch (IOException e) {

            throw e;

        }

    }

    public void deletar_linha(String tipo_classe, String linha_a_deletar) throws IOException{

        this.substituir_linha(tipo_classe, linha_a_deletar, "");

    }

    // receber linhas

    public String procurar_linha(String tipo_classe, ArrayList<String> dados) throws IOException{

        try (
            
        BufferedReader reader = Files.newBufferedReader(Path.of(caminho_por_tipo_de_classe(tipo_classe))))

        {

            String linha_atual;

            while ((linha_atual = reader.readLine()) != null) {

                int semelhancas = 0;

                for (String k : dados){

                    if(linha_atual.contains(k)){

                        semelhancas++;

                    }

                }

                if(semelhancas == dados.size()){

                    return linha_atual;

                }

            }

            return "";
            
        } catch(IOException e){

            throw e;

        }

    }

    // receber dados do arquivo

    public Object instanciar_por_linha(String tipo_classe, String linha) throws IOException{

        try{

            String[] lista_dados = linha.split(";;");

            // esse bloco de código antes do switch foi feito para pegar a linha do arquivo codigos e ver os ultimos códigos de cada classe para reatribuir elas após reinicialização do programa

            ArrayList<String> temp = new ArrayList();
            temp.add("");

            String linha_codigos = procurar_linha("codigos", temp);

            switch(tipo_classe){

                case "c" -> {

                    int ultimo_codigo = Integer.parseInt(linha_codigos.split(";;")[0]);

                    Cliente c = new Cliente(ultimo_codigo, lista_dados[1], lista_dados[2], lista_dados[3]);

                    return c;
                    
                }

                case "i" -> {


                    //Item_de_Vendas i = new Item_de_Vendas(lista_dados[0], lista_dados[1], lista_dados[2], lista_dados[3], lista_dados[4]);

                    //return i;

                }

                case "p" -> {

                    //int ultimo_codigo = Integer.parseInt(linha_codigos.split(";;")[1]);

                    //Produto p = new Produto(ultimo_codigo, lista_dados[1], lista_dados[2], lista_dados[3], lista_dados[4], lista_dados[5]);

                    //return p;

                }
                
                case "v" -> {

                    //int ultimo_codigo = Integer.parseInt(linha_codigos.split(";;")[2]);

                    //Venda v = new Venda(ultimo_codigo, lista_dados[1], lista_dados[2], lista_dados[3], lista_dados[4], lista_dados[5]);

                    //return v;

                }

            }

            return null;

        } catch(IOException e){

            throw e;

        }


    }

    public ArrayList<Object> criar_lista_por_arquivo(String tipo_classe) throws IOException{
        
        ArrayList<Object> resposta = new ArrayList();

        try {

            if(Files.size(Path.of(this.caminho_por_tipo_de_classe(tipo_classe))) == 0){

                return null;

            }

        } catch (IOException e){

            throw e;

        }

        try (
            
        BufferedReader reader = Files.newBufferedReader(Path.of(caminho_por_tipo_de_classe(tipo_classe)))
        
        ) {

            String linha_atual;

            while ((linha_atual = reader.readLine()) != null) {

                resposta.add(this.instanciar_por_linha(tipo_classe, linha_atual));

            }

            return resposta;
            
        } catch(IOException e){

            throw e;

        }

    }

}