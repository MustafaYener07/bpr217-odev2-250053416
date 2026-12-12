public class Main {
    public static void main(String[] args) {
       
        System.out.println("BPR217 Ödev 2 | Mustafa Yener Şahin | 250053416");
        System.out.println();

      
        Gonderi[] gonderiler = {
                new StandartGonderi("KG104501", "İdil Tuana", "Muhammet Yusuf", 3.5),
                new StandartGonderi("KG104502", "Kaan KaraKaya", "Muhammet Arslan", 12.0),
                new EkspresGonderi("KG104503", "Erdem Metin", "Berat Yanıkoğlu", 2.0, true),
                new EkspresGonderi("KG104504", "Ömer İnanç Tokmak", "Mustafa Yener Şahin", 4.5, false),
                new SogukZincirGonderi("KG104505", "Anadolu İlaç A.Ş.", "Akdeniz Eczanesi", 5.0, -18),
                new SogukZincirGonderi("KG104506", "Toros Süt Ürünleri", "Nehir Market", 8.0, 4),
                new UluslararasiGonderi("KG104507", "Antalya Tekstil Ltd.", "Hans Weber", 6.0, "Almanya", 220.0),
                new UluslararasiGonderi("KG104508", "Mavi Teknoloji A.Ş.", "Elena Rossi", 3.0, "İtalya", 0.0)
        };

        
        System.out.println("=== Gönderi Etiketleri ===");
        for (Gonderi gonderi : gonderiler) {
            gonderi.etiketYazdir();
        }

        
        double toplamCiro = 0;
        Gonderi enPahaliGonderi = gonderiler[0];
        int toplamTeslimGunu = 0;

        for (Gonderi gonderi : gonderiler) {
            double gonderiUcreti = gonderi.ucretHesapla();
            toplamCiro += gonderiUcreti;
            toplamTeslimGunu += gonderi.teslimGunu();
            if (gonderiUcreti > enPahaliGonderi.ucretHesapla()) {
                enPahaliGonderi = gonderi;
            }
        }

        double ortalamaTeslimGunu = (double) toplamTeslimGunu / gonderiler.length;

        System.out.println();
        System.out.println("=== Özet Hesaplamalar ===");
        System.out.printf("Toplam gönderi sayısı : %d%n", gonderiler.length);
        System.out.printf("Toplam ciro           : %.2f TL%n", toplamCiro);
        System.out.printf("En pahalı gönderi     : %s (%.2f TL)%n",
                enPahaliGonderi.getTakipNo(), enPahaliGonderi.ucretHesapla());
        System.out.printf("Ortalama teslim günü  : %.2f gün%n", ortalamaTeslimGunu);

        
        int ayniGunEkspresSayisi = 0;
        for (Gonderi gonderi : gonderiler) {
            if (gonderi instanceof EkspresGonderi) {
                EkspresGonderi ekspresGonderi = (EkspresGonderi) gonderi;
                if (ekspresGonderi.isAyniGun()) {
                    ayniGunEkspresSayisi++;
                }
            }
        }
        System.out.println("Aynı gün teslim edilecek ekspres gönderi sayısı: " + ayniGunEkspresSayisi);


        Gonderi indirimliGonderi = gonderiler[2];
        System.out.println();
        System.out.println("=== %15 İndirimli Ücret Hesabı ===");
        System.out.printf("Seçilen gönderi (%s) normal ücret       : %.2f TL%n",
                indirimliGonderi.getTakipNo(), indirimliGonderi.ucretHesapla());
        System.out.printf("Seçilen gönderi (%s) %%15 indirimli ücret: %.2f TL%n",
                indirimliGonderi.getTakipNo(), indirimliGonderi.ucretHesapla(15));

        // Hatalı Mesajwa
         //Gonderi soyutGonderiDenemesi = new Gonderi("KG000001", "Ömer Bahadır", "Eren Barış", 2.0);
    }
}
