import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import model.Bolum;
import model.Hasta;
import model.Randevu;
import model.RandevuDurumu;
import yapi.Kuyruk;

public class Poliklinik {
    private Set<Hasta> kayitliHastalar = new HashSet<>();
    private List<Randevu> randevular = new ArrayList<>();
    private Map<Bolum, Kuyruk<Randevu>> bekleyenler = new HashMap<>();

    public boolean hastaKaydet(Hasta hasta) {
        if (hasta == null) {
            throw new IllegalArgumentException("Kayıt edilecek hasta boş olamaz.");
        }
        return kayitliHastalar.add(hasta);
    }

    public int kayitliHastaSayisi() {
        return kayitliHastalar.size();
    }

    public List<Hasta> kayitliHastalariGetir() {
        return new ArrayList<>(kayitliHastalar);
    }

    public List<Randevu> randevulariGetir() {
        return new ArrayList<>(randevular);
    }

    public Randevu randevuOlustur(Hasta hasta, Bolum bolum, String saat) {
        if (hasta == null || !kayitliHastalar.contains(hasta)) {
            String ad = (hasta == null) ? "null" : hasta.getAdSoyad();
            throw new IllegalArgumentException("Kayıtlı olmayan hastaya randevu oluşturulamaz: " + ad);
        }
        Randevu yeniRandevu = new Randevu(hasta, bolum, saat);
        randevular.add(yeniRandevu);
        if (!bekleyenler.containsKey(bolum)) {
            bekleyenler.put(bolum, new Kuyruk<>());
        }
        bekleyenler.get(bolum).ekle(yeniRandevu);
        return yeniRandevu;
    }

    public Randevu siradakiniCagir(Bolum bolum) {
        if (bolum == null) {
            throw new IllegalArgumentException("Bölüm boş olamaz.");
        }
        if (!bekleyenler.containsKey(bolum) || bekleyenler.get(bolum).bosMu()) {
            System.out.println(bolum + " bölümünde bekleyen hasta yok.");
            return null;
        }
        Randevu siradakiRandevu = bekleyenler.get(bolum).siradakiniAl();
        siradakiRandevu.durumGuncelle(RandevuDurumu.MUAYENEDE);
        System.out.println(bolum + " bölümüne çağrılan hasta: "
                + siradakiRandevu.getHasta().getAdSoyad() + " (" + siradakiRandevu.getSaat() + ")");
        return siradakiRandevu;
    }

    public Map<Bolum, Integer> bolumBazindaBekleyenSayisi() {
        Map<Bolum, Integer> sayilar = new HashMap<>();
        for (Bolum bolum : Bolum.values()) {
            if (bekleyenler.containsKey(bolum)) {
                sayilar.put(bolum, bekleyenler.get(bolum).boyut());
            } else {
                sayilar.put(bolum, 0);
            }
        }
        return sayilar;
    }

    public Bolum enKalabalikBolum() {
        Map<Bolum, Integer> bekleyenSayilari = bolumBazindaBekleyenSayisi();
        Bolum enKalabalik = null;
        int enCokBekleyen = 0;
        for (Bolum bolum : Bolum.values()) {
            Integer bekleyenSayisi = bekleyenSayilari.get(bolum);
            if (bekleyenSayisi != null && bekleyenSayisi.intValue() > enCokBekleyen) {
                enCokBekleyen = bekleyenSayisi.intValue();
                enKalabalik = bolum;
            }
        }
        return enKalabalik;
    }

    public int tahminiBeklemeDakikasi(Bolum bolum) {
        if (bolum == null || !bekleyenler.containsKey(bolum)) {
            return 0;
        }
        return bekleyenler.get(bolum).boyut() * bolum.getMuayeneDakikasi();
    }

    public void randevulariSiraliYazdir(Comparator<Randevu> karsilastirici) {
        List<Randevu> kopya = new ArrayList<>(randevular);
        kopya.sort(karsilastirici);
        for (int indeks = 0; indeks < kopya.size(); indeks++) {
            System.out.println("  " + (indeks + 1) + ". " + kopya.get(indeks));
        }
    }
}
