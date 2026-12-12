public class Main {
    public static void main(String[] args) {
        System.out.println("BPR217 Ödev 2 | Furkan Say | 250053412");
        System.out.println();

        Gonderi[] gonderiler = new Gonderi[8];
        gonderiler[0] = new StandartGonderi("KG145821", "Emre Karaca", "Mert Öztürk", 4.5);
        gonderiler[1] = new StandartGonderi("KG192304", "Seda Polat", "Buse Aksoy", 12.0);
        gonderiler[2] = new EkspresGonderi("KG274910", "Kaan Yavuz", "Ece Koç", 2.0, true);
        gonderiler[3] = new EkspresGonderi("KG283415", "Onur Güler", "Tolga Aydın", 6.5, false);
        gonderiler[4] = new SogukZincirGonderi("KG351208", "Alanya Medikal", "Özel Anadolu Hastanesi", 3.0, -18);
        gonderiler[5] = new SogukZincirGonderi("KG394012", "Toros Süt Ürünleri", "Akdeniz Şarküteri", 15.0, 4);
        gonderiler[6] = new UluslararasiGonderi("KG410522", "kerem demirci", "lukas weber", 5.0, "almanya", 120.0);
        gonderiler[7] = new UluslararasiGonderi("KG489033", "deniz kaya", "sophie martin", 3.2, "fransa", 0.0);


        for (int i = 0; i < gonderiler.length; i++) {
            gonderiler[i].etiketYazdir();
        }

        double toplamCiro = 0;
        double enYuksekUcret = -1;
        String enPahaliTakipNo = "";
        int toplamTeslimGunu = 0;

        for (int i = 0; i < gonderiler.length; i++) {
            double ucret = gonderiler[i].ucretHesapla();
            toplamCiro += ucret;

            if (ucret > enYuksekUcret) {
                enYuksekUcret = ucret;
                enPahaliTakipNo = gonderiler[i].getTakipNo();
            }

            toplamTeslimGunu += gonderiler[i].teslimGunu();
        }

        double ortalamaTeslimGunu = (double) toplamTeslimGunu / gonderiler.length;

        System.out.println();
        System.out.printf("toplam ciro: %.2f TL%n", toplamCiro);
        System.out.println("en pahalı gönderi: " + enPahaliTakipNo + " (" + String.format("%.2f", enYuksekUcret) + " tl)");
        System.out.printf("ortalama teslimat günü: %.2f gün%n", ortalamaTeslimGunu);

        int ayniGunEkspresSayisi = 0;
        for (int i = 0; i < gonderiler.length; i++) {
            if (gonderiler[i] instanceof EkspresGonderi) {
                EkspresGonderi ekspres = (EkspresGonderi) gonderiler[i];
                if (ekspres.isAyniGun()) {
                    ayniGunEkspresSayisi++;
                }
            }
        }
        System.out.println("aynı gün ekspres sayısı: " + ayniGunEkspresSayisi);

        double indirimliUcret = gonderiler[2].ucretHesapla(15);
        System.out.printf("%s takip numaralı gönderinin %%15 indirimli ücreti: %.2f TL%n",
                gonderiler[2].getTakipNo(), indirimliUcret);

       //soyut sınıfın test satırıdır burası // Gonderi soyutTest = new Gonderi("KG000001", "Murat Tekin", "Hakan Erdem", 2.0);
    }
}
