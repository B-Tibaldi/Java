import java.util.Scanner;
public class Triangulo {
    private float lado1;
    private float lado2;
    private float lado3;

    public Triangulo (float lado1, float lado2, float lado3) {
      this.lado1 = 3;
      this.lado2 = 4;
      this.lado3 = 5;
    }
  
    public float getLado1() {
        return lado1;
    }
    public float getLado2() {
        return lado2;
    }
    public float getLado3(){
        return lado3;
    }
    public void setLado1(float lado1) {
        if (lado1 > 0) {
            this.lado1 = lado1;
        }
        else System.out.println("Valor invalido");
    }
    public void setLado2(float lado2) {
        if (lado2 > 0) {
            this.lado2 = lado2;
        }
        else System.out.println("Valor Invalido");
    }
    public void setLado3(float lado3) {
        if (lado3 > 0) {
            this.lado3 = lado3;
        }
        else System.out.println(("Valor Invalido"));
    }
  
    public boolean verificaTriangulo (float lado1, float lado2, float lado3) {
        if((lado1 < (lado2 + lado3)) && (lado2 < (lado1 + lado3)) && (lado3 < (lado1 + lado2))) {
            return true;
        }
        return false;
    }
    public void alteraValor (float lado1, float lado2, float lado3) {
     System.out.println("Lado 1 original:" + lado1 + " Lado 2 original: " + lado2 + " Lado 3 original: " + lado3);
     Scanner sc = new Scanner(System.in);
     lado1 = sc.nextFloat();
     lado2 = sc.nextFloat();
     lado3 = sc.nextFloat();
     sc.close();
     System.out.println("Lados 1, 2 e 3 alterados, respectivamente: " + lado1 + " " + lado2 + " " + lado3);
    }

    public void tipoTriangulo (float lado1, float lado2, float lado3)
    {
        if (verificaTriangulo(lado1,lado2,lado3))
        {

            if ((lado1 == lado2) && (lado2 == lado3) && (lado1 == lado3))
            {
                System.out.println("Equilátero");
            }

            if (((lado1 == lado2) && (lado1 != lado3) && (lado2 != lado3)) || ((lado1 == lado3) && (lado1 != lado2) && (lado3 != lado2)) || (lado2 == lado3) && (lado2 != lado1) && (lado3 != lado1))
            {
              System.out.println("Isóceles");
            }

            if ((lado1 != lado2) && (lado2 != lado3) && (lado1 != lado3))
            {
                System.out.println("Escaleno");
            }
        }
    }
}
