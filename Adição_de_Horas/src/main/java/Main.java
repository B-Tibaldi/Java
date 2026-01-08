import java.util.Scanner;

public class Main {

  public static void main(String args[]) {
    System.out.println("Digite uma hora, Minuto e Segundo:");
    Scanner sc = new Scanner (System.in);
    int hora = sc.nextInt();
    int min = sc.nextInt();
    int sec = sc.nextInt();
    Tempo obj = new Tempo(hora, min, sec);
    //cria-se o objeto obj. COMPARE COM O DO SCAN POR EXEMPLO
    System.out.println("Tempo: " + obj.organizaTempo());
    //o método organizaTempo é chamado especificamente para esse objeto.
    System.out.println("Digite um horario para ser acrescentado:");
    int hora1 = sc.nextInt();
    int min1 = sc.nextInt();
    int sec1 = sc.nextInt();
    sc.close();

    Tempo novoTempo = new Tempo (hora, min, sec, hora1, min1, sec1);

    System.out.println("Novo Tempo: " + novoTempo.acrescentaTempo());
    
  }
}

