import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    System.out.println("Digite as coordenadas de um ponto:");
    Scanner sc = new Scanner(System.in);
    float x = sc.nextFloat();
    float y = sc.nextFloat();
    System.out.println("Digite as coordenadas de um segundo ponto:");
    float x1 = sc.nextFloat();
    float y1 = sc.nextFloat();
    sc.close();
    Ponto obj = new Ponto(x,y,x1,y1);
    System.out.println("A distancia desses dois pontos eh: " + obj.distanciaPontos());
  }
}