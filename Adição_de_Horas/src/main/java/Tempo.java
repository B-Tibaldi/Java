public class Tempo {
    private int hora, min, sec, hora1, min1, sec1;

  public Tempo (int hora, int min, int sec, int hora1, int min1, int sec1) {
    if(verificaHora(hora)) this.hora = hora;
    else this.hora = 0;
    if(verificaMin(min)) this.min = min;
    else this.min = 0;
    if(verificaSec(sec)) this.sec = sec;
    else this.sec = 0;
    if(verificaHora(hora1)) this.hora1 = hora1;
    else this.hora1 = 0;
    if(verificaMin(min1)) this.min1 = min1;
    else this.min1 = 0;
    if(verificaSec(sec1)) this.sec1 = sec1;
    else this.sec1 = 0;
  }

  public Tempo (int hora, int min, int sec) {
    this(hora, min, sec, 0, 0, 0);
  }

  public Tempo (int hora, int min) {
    this(hora, min, 0, 0, 0, 0);
  }

  public Tempo (int hora) {
    this(hora, 0, 0, 0, 0, 0);
  }

    public int getHora() {
        return hora;
    }
    public int getMin() {
        return min;
    }
    public int getSec() {
        return sec;
    }

    public boolean verificaHora (int hora) {
        if(hora >= 0 && hora < 24) return true;
        else return false;
    }
    public boolean verificaMin (int min) {
        if(min >= 0 && min < 60) return true;
        else return false;
    }
    public boolean verificaSec (int sec) {
        if(sec >= 0 && sec < 60) return true;
        else return false;
    }

    public void setHora(int hora) {
        if(verificaHora(hora)) this.hora = hora;
    }
    public void setMin(int min) {
        if(verificaMin(min)) this.min = min;
    }
    public void setSec(int sec) {
        if(verificaSec(sec)) this.sec = sec;
    }
    public String organizaTempo () {
      String horaFormatada = String.format("%02d", hora);
      String minFormatado = String.format("%02d", min);
      String secFormatado = String.format("%02d", sec);
      return horaFormatada + minFormatado + secFormatado;
    }
    public int getHora1 () {
      return hora1;
    }
    public int getMin1 () {
      return min1;
    }
    public int getSec1 () {
      return sec1;
    }
    public void setHora1 (int hora1) {
      if(verificaHora(hora1)) this.hora1 = hora1;
    }
    public void setMin1 (int min1) {
      if(verificaMin(min1)) this.min1 = min1;
    }
    public void setSec1 (int sec1) {
      if(verificaSec(sec1)) this.sec1 = sec1;
    }
    public String acrescentaTempo () {
      int horaT = hora + hora1;
      int minT = min + min1;
      int secT = sec + sec1;
      if(horaT > 23) horaT = horaT - 24;
      if(minT > 59) {
        minT = minT - 60;
        horaT++;
      }
      if(secT > 59) {
        secT = secT - 60;
        minT++;
      }
      String horaFinalFormatada = String.format("%02d", horaT);
      String minFinalFormatado = String.format("%02d", minT);
      String secFinalFormatado = String.format("%02d", secT);

      return horaFinalFormatada + minFinalFormatado + secFinalFormatado;
    }
}
