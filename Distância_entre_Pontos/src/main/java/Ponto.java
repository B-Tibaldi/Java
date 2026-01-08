public class Ponto {
  private float x;
  private float y;
  private float x1;
  private float y1;

  public float getX() {
    return x;
  }

  public float getY() {
    return y;
  }

  public float getX1() {
    return x1;
  }

  public float getY1() {
    return y1;
  }

  public Ponto(float x, float y, float x1, float y1) {
    if (verificaPonto(x)) {
      this.x = x;
    }
    if(verificaPonto(y)) {
      this.y = y;
    }
    if(verificaPonto(x1)) {
      this.x1 = x1;
    }
    if(verificaPonto(y1)) {
      this.y1 = y1;
    }
  }

  public Ponto(float x, float y) {
    this(x, y, 0, 0);
  }

  public Ponto () {
    this(0,0);
  }

  public void setX(float x) {
    if (verificaPonto(x)) this.x = x;
  }

  public void setY(float y) {
    if (verificaPonto(y)) this.y = y;
  }

  public void setX1(float x1) {
    if(verificaPonto(x1)) this.x1 = x1;
  }

  public void setY1(float y1) {
    if(verificaPonto(y1)) this.y1 = y1;
  }

  public boolean verificaPonto(float i) {
    if (i >= 0)
      return true;
    else {
      System.out.println("Valor Invalido");
      return false;
    }
  }

  public double distanciaPontos() {
    double z;
    z = Math.sqrt((x - x1) * (x - x1) + (y - y1) * (y - y1));
    return z;
  }
}
