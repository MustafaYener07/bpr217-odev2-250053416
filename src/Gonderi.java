public abstract class Gonderi {
    private final String takipNo;
    private String gonderen;
    private String alici;
    private double agirlikKg;

    protected Gonderi(String takipNo, String gonderen, String alici, double agirlikKg) {
        if (takipNo == null || !takipNo.startsWith("KG") || takipNo.length() != 8) {
            throw new IllegalArgumentException(
                    "Takip numarası boş olamaz, \"KG\" ile başlamalı ve tam 8 karakter olmalıdır.");
        }
        if (gonderen == null || gonderen.isBlank()) {
            throw new IllegalArgumentException("Gönderen bilgisi boş olamaz.");
        }
        if (alici == null || alici.isBlank()) {
            throw new IllegalArgumentException("Alıcı bilgisi boş olamaz.");
        }
        if (agirlikKg <= 0 || agirlikKg > 50) {
            throw new IllegalArgumentException("Ağırlık 0'dan büyük ve en fazla 50 kg olmalıdır.");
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

    public abstract double ucretHesapla();

    public abstract int teslimGunu();

    protected double agirlikUcreti(double kgBasinaUcret) {
        return agirlikKg * kgBasinaUcret;
    }

    public double ucretHesapla(double indirimYuzdesi) {
        if (indirimYuzdesi < 0 || indirimYuzdesi > 50) {
            throw new IllegalArgumentException("İndirim yüzdesi 0 ile 50 arasında olmalıdır.");
        }
        return ucretHesapla() * (1 - indirimYuzdesi / 100.0);
    }

    @Override
    public String toString() {
        return "Takip No: " + takipNo
                + " | Gönderen: " + gonderen
                + " | Alıcı: " + alici
                + " | Ağırlık: " + agirlikKg + " kg";
    }

    public final void etiketYazdir() {
        String teslimBilgisi = teslimGunu() == 0 ? "0 gün (Aynı gün)" : teslimGunu() + " gün";
        System.out.printf("Takip No: %s | Alıcı: %s | Ücret: %.2f TL | Teslim: %s%n",
                takipNo, alici, ucretHesapla(), teslimBilgisi);
    }
}
