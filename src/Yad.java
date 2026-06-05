public class Yad {
    private String imya;
    private String imyaVreditelya;
    private int cena;

    public Yad(String imya,
               String imyaVreditelya,
               int cena)
    {
        this.imya = imya;
        this.imyaVreditelya = imyaVreditelya;
        this.cena = cena;
    }

    public String getName() {
        return imya;
    }

    public String getTargetPestName() {
        return imyaVreditelya;
    }

    public int getCost() {
        return cena;
    }

    public String toString() {
        return imya + " (против " + imyaVreditelya + ", цена: " + cena + ")";
    }
}