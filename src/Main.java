public class Main {

    public static void main(String[] args){

        try{

            System.out.println("Pasta atual: " + System.getProperty("user.dir"));

            Menu menu = new Menu();

        } catch(Exception e){

            System.out.println(e);

        }

    }

}