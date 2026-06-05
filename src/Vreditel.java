public abstract class Vreditel {

    private String imya;
    private String celuTip;
    private int silaUrona;

    public Vreditel(String imya,
                    String celuTip,
                    int silaUrona) {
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


    @Override
    public String toString() {
        return imya + " (вредит: " + celuTip + ", сила: " + silaUrona + ")";
    }
}