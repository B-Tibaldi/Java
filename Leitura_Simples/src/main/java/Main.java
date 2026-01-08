import java.util.Scanner;
//é preciso importar uma biblioteca(?) para utilizar scanner

public class Main {

  public static void main(String[] args) {
    System.out.println("Digite seu nome: ");
    Scanner sc = new Scanner(System.in);
    // é preciso declarar um scanner para que possa ser feito o escaneamento
    String nome = sc.nextLine();
    System.out.println("Digite dois numeros, " + nome);
    int numero1 = sc.nextInt();
    int numero2 = sc.nextInt();
    sc.close();
    // Fecha o scanner para evitar perda de memória (?)
    int produto = numero1 * numero2;
    System.out.println("O produto desses dois numeros eh " + produto);
  }
}