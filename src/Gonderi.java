public abstract class Gonderi {
    private final String takipNo;
    private String gonderen;
    private String alici;
    private double agirlikKg;

    public Gonderi(String takipNo, String gonderen, String alici, double agirlikKg) {
        if (takipNo == null || !takipNo.startsWith("KG") || takipNo.length() != 8) {
            throw new IllegalArgumentException("Takip numarasi KG ile baslamalı ve 8 karakter olmalıdır.");
        }
        if (gonderen == null || gonderen.isBlank()) {
            throw new IllegalArgumentException("Gönderen bilgisi boş olmaz.");
        }
        if (alici == null || alici.isBlank()) {
            throw new IllegalArgumentException("Alıcı bilgisi boş olmaz.");
        }
        if (agirlikKg <= 0 || agirlikKg > 50) {
            throw new IllegalArgumentException("Ağırlık 0 ile 50 kg arasında olmalı.");
        }

        this.takipNo = takipNo;
        this.gonderen = gonderen;
        this.alici = alici;
        this.agirlikKg = agirlikKg;
    }

    public String getTakipNo() {
        return takipNo;
    }

    public String getGonderen() {
        return gonderen;
    }

    public String getAlici() {
        return alici;
    }

    public double getAgirlikKg() {
        return agirlikKg;
    }

    protected double agirlikUcreti(double kgBasinaUcret) {
        return this.agirlikKg * kgBasinaUcret;
    }

    public abstract double ucretHesapla();

    public abstract int teslimGunu();

    public double ucretHesapla(double indirimYuzdesi) {
        if (indirimYuzdesi < 0 || indirimYuzdesi > 50) {
            throw new IllegalArgumentException("İndirim yüzdesi 0 ile 50 arasinda olmalıdır.");
        }
        return ucretHesapla() * (1 - indirimYuzdesi / 100.0);
    }

    @Override
    public String toString() {
        return "Takip No: " + takipNo + " | Gönderen: " + gonderen + " | Alıcı: " + alici + " | Ağırlık: " + agirlikKg + " kg";
    }

    public final void etiketYazdir() {
        System.out.println("------------------------------------");
        System.out.println("KARGO ETİKETİ - Takip No: " + takipNo);
        System.out.println("Alıcı       : " + alici);
        System.out.printf("Ücret       : %.2f TL%n", ucretHesapla());
        System.out.println("Teslim Günü : " + teslimGunu() + " gün");
        System.out.println("------------------------------------");
    }
}
