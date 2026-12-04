public class MainTESTE {

    public static void main(String[] args){

        Gerenciador_de_Arquivos g = new Gerenciador_de_Arquivos();

        try {

            Sistema sistema = new Sistema(g, g.criar_lista_por_arquivo("p"), g.criar_lista_por_arquivo("v"), g.criar_lista_por_arquivo("c"));

        } catch(Exception e){

            System.out.println(e.getMessage());

        }

    }

}