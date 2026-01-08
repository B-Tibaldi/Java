import java.rmi.*;
import java.rmi.server.*;
import java.rmi.registry.*;

public class HelloServer extends UnicastRemoteObject{
    public HelloServer() throws RemoteException{
        super();
    }

    public static void main(String[] args) {
        try {
            HelloServer obj = new HelloServer();
            Naming.rebind("//localhost/HelloWorld", obj);
        }
        catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
    }

    public String hello() throws RemoteException {
        System.out.println("Executando hello()");
        return "Hello!";
    }
}
