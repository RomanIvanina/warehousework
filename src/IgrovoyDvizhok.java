import java.util.ArrayList;
import java.util.Random;

public class IgrovoyDvizhok {
    private Sklad sklad;
    private Magazin magazin;
    private Random sluchay;
    private int den;
    private ArrayList<Yad> inventar;

    public IgrovoyDvizhok(Sklad sklad, Magazin magazin) {
        this.sklad = sklad;
        this.magazin = magazin;
        this.sluchay = new Random();
        this.den = 0;
        this.inventar = new ArrayList<Yad>();
    }

    public int getDay() {
        return den;
    }

    public void nextDay() {
        den++;
        sobratArentu();
        sozdatVrediteley();
        nanestiUron();
        sluchaynoeSobytie();
    }

    private void sobratArentu() {
        int vsego = sklad.getTotalResourceQuantity();
        int arenda = vsego / 10;
        sklad.addMoney(arenda);
    }

    private void sozdatVrediteley() {
        Resurs eda = sklad.findResourceByName("Яблоки");
        Resurs stroyka = sklad.findResourceByName("Цемент");
        if (eda != null && stroyka != null && eda.getQuantity() > 20 && stroyka.getQuantity() > 20) {
            if (sluchay.nextDouble() < 0.3 && sklad.findPestByName("Крыса") == null) {
                sklad.addPest(new Krisa());
            }
        }
        if (eda != null && eda.getQuantity() > 30 && sluchay.nextDouble() < 0.4) {
            if (sklad.findPestByName("Моль") == null) {
                sklad.addPest(new Mol());
            }
        }
        if (sluchay.nextDouble() < 0.2 && sklad.findPestByName("Плесень") == null) {
            sklad.addPest(new Plesen());
        }
    }

    private void nanestiUron() {
        ArrayList<Vreditel> vrediteli = sklad.getPests();
        for (int i = 0; i < vrediteli.size(); i++) {
            Vreditel v = vrediteli.get(i);
            String tipTseli = v.getTargetType();
            int sila = v.getDamagePower();
            ArrayList<Resurs> resursy = sklad.getResources();
            for (int j = 0; j < resursy.size(); j++) {
                Resurs r = resursy.get(j);
                if (r.getType().equals(tipTseli)) {
                    r.addQuantity(-sila);
                    break;
                }
            }
        }
    }

    private void sluchaynoeSobytie() {
        int r = sluchay.nextInt(100);
        if (r < 10) {
            int ukrali = sklad.getTotalResourceQuantity() / 20 + 1;
            Resurs lyuboy = sklad.getResources().get(0);
            if (lyuboy != null) {
                lyuboy.addQuantity(-ukrali);
            }
        } else if (r < 15) {
            int sgorelo = sklad.getTotalResourceQuantity() / 10 + 2;
            for (int i = 0; i < sklad.getResources().size(); i++) {
                Resurs res = sklad.getResources().get(i);
                int poterya = Math.min(res.getQuantity(), sgorelo / 2);
                res.addQuantity(-poterya);
            }
        }
    }

    public boolean buyPoison(String imyaYada) {
        Yad yad = magazin.getPoisonByName(imyaYada);
        if (yad != null && sklad.subtractMoney(yad.getCost())) {
            Yad novyYad = new Yad(yad.getName(), yad.getTargetPestName(), yad.getCost());
            inventar.add(novyYad);
            return true;
        }
        return false;
    }

    public boolean usePoison(String imyaYada) {
        for (int i = 0; i < inventar.size(); i++) {
            Yad yad = inventar.get(i);
            if (yad.getName().equals(imyaYada)) {
                String tsel = yad.getTargetPestName();
                Vreditel vredit = sklad.findPestByName(tsel);
                if (vredit != null) {
                    sklad.removePest(vredit);
                    inventar.remove(i);
                    return true;
                } else {
                    return false;
                }
            }
        }
        return false;
    }

    public Sklad getWarehouse() {
        return sklad;
    }

    public Magazin getStore() {
        return magazin;
    }

    public ArrayList<Yad> getInventory() {
        return inventar;
    }
}