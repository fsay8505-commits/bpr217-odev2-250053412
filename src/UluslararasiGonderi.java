public class UluslararasiGonderi extends Gonderi {
    private String ulke;
    private double gumrukBedeli;

    public UluslararasiGonderi(String takipNo, String gonderen, String alici, double agirlikKg, String ulke, double gumrukBedeli) {
        super(takipNo, gonderen, alici, agirlikKg);
        if (ulke == null || ulke.isBlank()) {
            throw new IllegalArgumentException("ülke bilgisi boş olmaz");
        }
        if (gumrukBedeli < 0) {
            throw new IllegalArgumentException("gümrük bedeli eksi olamaz");
        }
        this.ulke = ulke;
        this.gumrukBedeli = gumrukBedeli;
    }

    public String getUlke() {
        return ulke;
    }

    public double getGumrukBedeli() {
        return gumrukBedeli;
    }

    @Override
    public double ucretHesapla() {
        return 150 + agirlikUcreti(25) + gumrukBedeli;
    }

    @Override
    public int teslimGunu() {
        return 7;
    }

    @Override
    public String toString() {
        return "uluslararası - " + super.toString() + "ülke: " + ulke + "gümrük: " + gumrukBedeli + "tl";
    }
}
