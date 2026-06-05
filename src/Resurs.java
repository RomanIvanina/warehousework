public class Resurs {
    private String imya;
    private int kolichestvo;
    private String tip;

    public Resurs(String imya,
                  int kolichestvo,
                  String tip) {
        this.imya = imya;
        this.kolichestvo = kolichestvo;
        this.tip = tip;
    }

    public String getName() {
        return imya;
    }

    public int getQuantity() {
        return kolichestvo;
    }

    public void setQuantity(int kolichestvo) {
        if (kolichestvo < 0)
            kolichestvo = 0;
        this.kolichestvo = kolichestvo;
    }

    public String getType() {
        return tip;
    }

    public void addQuantity
            (int skolko)
    {
        this.kolichestvo += skolko;
        if (this.kolichestvo < 0)
            this.kolichestvo = 0;
    }

    public String toString() {
        return imya + " (" + tip + "): " + kolichestvo;
    }
}