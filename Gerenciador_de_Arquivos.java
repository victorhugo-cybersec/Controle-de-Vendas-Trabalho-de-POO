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

            default -> throw new IOException(); // esse estilo de switch, foi o vscode que recomendou, não coloquei em IA.

        }

    }

    // sessão de verificação dos arquivos e alimentação do sistema

    // verifica se os arquivos estão vazios

    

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

}