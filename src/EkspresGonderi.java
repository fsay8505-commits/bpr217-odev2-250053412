public class EkspresGonderi extends Gonderi {
    private boolean ayniGun;

    public EkspresGonderi(String takipNo, String gonderen, String alici, double agirlikKg, boolean ayniGun) {
        super(takipNo, gonderen, alici, agirlikKg);
        this.ayniGun = ayniGun;
    }

    public boolean isAyniGun() {
        return ayniGun;
    }

    @Override
    public double ucretHesapla() {
        double toplam = 70 + agirlikUcreti(12);
        if (ayniGun) {
            toplam += 50;
        }
        return toplam;
    }

    @Override
    public int teslimGunu() {
        return ayniGun ? 0 : 1;
    }

    @Override
    public String toString() {
        return "[ekspres] " + super.toString() + "  aynı gün: " + (ayniGun ? "evet" : "hayır");
    }
}
