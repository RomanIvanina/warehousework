import java.util.ArrayList;

public class Sklad {
    private ArrayList<Resurs> resursy;
    private ArrayList<Vreditel> vrediteli;
    private int dengi;

    public Sklad
            (int nachalnyeDengi) {
        resursy = new
                ArrayList<Resurs>();
        vrediteli = new
                ArrayList<Vreditel>();
        dengi = nachalnyeDengi;

        resursy.add(new Resurs("Яблоки", 100, "продукты"));
        resursy.add(new Resurs("Цемент", 50, "стройматериалы"));
        resursy.add(new Resurs("Мыло", 30, "химия"));
    }

    public ArrayList<Resurs>
    getResources()
    {

        return resursy;
    }

    public ArrayList<Vreditel>
    getPests()
    {
        return vrediteli;
    }

    public int getMoney() {

        return dengi;
    }

    public void setMoney
            (int dengi) {

        this.dengi = dengi;
    }

    public void addMoney
            (int skolko) {

        this.dengi += skolko;
    }

    public boolean subtractMoney(int skolko) {
        if (dengi >= skolko) {
            dengi -= skolko;
            return true;
        }
        return false;
    }

    public void addResource(Resurs resurs) {

        resursy.add(resurs);
    }

    public boolean removeResource(String imya, int skolko) {
        Resurs res = findResourceByName(imya);
        if (res != null && res.getQuantity() >= skolko) {
            res.addQuantity(-skolko);
            return true;
        }
        return false;
    }

    public void addPest(Vreditel vredit) {
        vrediteli.add(vredit);
    }

    public void removePest(Vreditel vredit) {
        for (int i = 0; i < vrediteli.size(); i++) {
            if (vrediteli.get(i).getName().equals(vredit.getName())) {
                vrediteli.remove(i);
                break;
            }
        }
    }

    public Resurs findResourceByName(String imya) {
        for (int i = 0; i < resursy.size(); i++) {
            if (resursy.get(i).getName().equals(imya)) {
                return resursy.get(i);
            }
        }
        return null;
    }

    public Vreditel findPestByName(String imya) {
        for (int i = 0; i < vrediteli.size(); i++) {
            if (vrediteli.get(i).getName().equals(imya)) {
                return vrediteli.get(i);
            }
        }
        return null;
    }

    public int getTotalResourceQuantity() {
        int summa = 0;
        for (int i = 0; i < resursy.size(); i++) {
            summa += resursy.get(i).getQuantity();
        }
        return summa;
    }
}