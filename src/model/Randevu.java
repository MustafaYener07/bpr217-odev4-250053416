package model;

public class Randevu {
    private final Hasta hasta;
    private final Bolum bolum;
    private final String saat;
    private RandevuDurumu durum;

    public Randevu(Hasta hasta, Bolum bolum, String saat) {
        if (hasta == null) {
            throw new IllegalArgumentException("Randevu için hasta boş olamaz.");
        }
        if (bolum == null) {
            throw new IllegalArgumentException("Randevu için bölüm boş olamaz.");
        }
        if (!saatGecerliMi(saat)) {
            throw new IllegalArgumentException("Saat 'SS:DD' biçiminde (ör. 09:30) olmalıdır: " + saat);
        }
        this.hasta = hasta;
        this.bolum = bolum;
        this.saat = saat;
        this.durum = RandevuDurumu.BEKLIYOR;
    }

    private static boolean saatGecerliMi(String saat) {
        if (saat == null || saat.length() != 5 || saat.charAt(2) != ':') {
            return false;
        }
        if (!Character.isDigit(saat.charAt(0)) || !Character.isDigit(saat.charAt(1))
                || !Character.isDigit(saat.charAt(3)) || !Character.isDigit(saat.charAt(4))) {
            return false;
        }
        int saatDegeri = Integer.parseInt(saat.substring(0, 2));
        int dakikaDegeri = Integer.parseInt(saat.substring(3, 5));
        return saatDegeri >= 0 && saatDegeri <= 23 && dakikaDegeri >= 0 && dakikaDegeri <= 59;
    }

    public void durumGuncelle(RandevuDurumu yeniDurum) {
        if (yeniDurum == null) {
            throw new IllegalArgumentException("Yeni randevu durumu boş olamaz.");
        }
        if (durum.kapandiMi()) {
            throw new IllegalStateException("Kapanmış randevunun durumu değiştirilemez (" + durum + ").");
        }
        this.durum = yeniDurum;
    }

    public Hasta getHasta() {
        return hasta;
    }

    public Bolum getBolum() {
        return bolum;
    }

    public String getSaat() {
        return saat;
    }

    public RandevuDurumu getDurum() {
        return durum;
    }

    @Override
    public String toString() {
        return saat + " | " + bolum + " | " + hasta.getAdSoyad() + " (" + hasta.getHastaNo() + ") | " + durum;
    }
}
