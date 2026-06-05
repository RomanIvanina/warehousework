import java.util.ArrayList;

public class Magazin {
    private ArrayList<Yad> yady;

    public Magazin() {
        yady = new ArrayList<Yad>();
        yady.add(new Yad("Крысиный яд", "Крыса", 150));
        yady.add(new Yad("Инсектицид", "Моль", 120));
        yady.add(new Yad("Антиплесень", "Плесень", 100));
    }

    public ArrayList<Yad> getPoisons() {
        return yady;
    }

    public Yad getPoisonByName(String imya) {
        for (int i = 0; i < yady.size(); i++) {
            if (yady.get(i).getName().equals(imya)) {
                return yady.get(i);
            }
        }
        return null;
    }
}