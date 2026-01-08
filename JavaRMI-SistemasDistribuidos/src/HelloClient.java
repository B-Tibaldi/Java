import java.rmi.Naming;

public class HelloClient {
    public static void main(String[] args) {
        try {
            HelloWorld obj = (HelloWorld)Naming.lookup("//" + args[0] + "/HelloWorld");
        }
        catch (Exception ex){
            System.out.println("Hello World" + ex.getMessage());
        }
    }
}
