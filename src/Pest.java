public class Pest {
    private String imya;
    private String celuTip;
    private int silaUrona;

    public Pest(String imya, String celuTip, int silaUrona) {
        this.imya = imya;
        this.celuTip = celuTip;
        this.silaUrona = silaUrona;
    }

    public String getName() {
        return imya;
    }

    public String getTargetType() {
        return celuTip;
    }

    public int getDamagePower() {
        return silaUrona;
    }

    public String toString() {
        return imya + " (вредит: " + celuTip + ", сила: " + silaUrona + ")";
    }
}