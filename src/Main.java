import java.util.List;
import java.util.Map;
import model.Bolum;
import model.Hasta;
import model.Randevu;
import model.RandevuDurumu;
import siralama.BolumVeSaateGoreKarsilastirici;
import siralama.SaateGoreKarsilastirici;
import yapi.Yardimci;

public class Main {
    public static void main(String[] args) {
        
        System.out.println("BPR217 Ödev 4 | Mustafa Yener Şahin | 250053416");
        System.out.println();

        System.out.println("--- Bölümler ve Muayene Süreleri ---");
        for (Bolum bolum : Bolum.values()) {
            System.out.println("  " + bolum + " (" + bolum.name() + "): "
                    + bolum.getMuayeneDakikasi() + " dk");
        }

        Poliklinik poliklinik = new Poliklinik();

        
        System.out.println();
        System.out.println("--- Hasta Kayıtları ve Mükerrer Kayıt Testi ---");
        Hasta ErdemMetin = new Hasta(100001, "Erdem Metin", 2010);
        Hasta BeratYanikoglu = new Hasta(100002, "Berat Yanıkoğlu", 2009);
        Hasta MuhammetYusuf = new Hasta(100003, "Muhammet Yusuf ", 2001);
        Hasta KaanKara = new Hasta(100004, "Kaan Kara", 1992);
        Hasta EmreCakır = new Hasta(100005, "Emre Çakır", 2008);
        Hasta RabiaIsmail = new Hasta(100006, "Rabia İsmail", 1995);

        poliklinik.hastaKaydet(ErdemMetin);
        poliklinik.hastaKaydet(BeratYanikoglu);
        poliklinik.hastaKaydet(MuhammetYusuf);
        poliklinik.hastaKaydet(KaanKara);
        poliklinik.hastaKaydet(EmreCakır);
        poliklinik.hastaKaydet(RabiaIsmail);
        System.out.println("6 hasta kaydedildi. Küme boyutu: " + poliklinik.kayitliHastaSayisi());

        Hasta ayniNumaraliHasta = new Hasta(100001, "Ayşe Yılmaz (Tekrar)", 1998);
        boolean tekrarKayitSonucu = poliklinik.hastaKaydet(ayniNumaraliHasta);
        System.out.println("Aynı hasta numarası (100001) ile tekrar kayıt sonucu: "
                + tekrarKayitSonucu + " | Küme boyutu: " + poliklinik.kayitliHastaSayisi());

        
        System.out.println();
        System.out.println("--- Randevu Oluşturma ve Kayıtsız Hasta Testi ---");
        poliklinik.randevuOlustur(ErdemMetin, Bolum.DAHILIYE, "10:30");
        poliklinik.randevuOlustur(RabiaIsmail , Bolum.GOZ, "09:30");
        poliklinik.randevuOlustur(MuhammetYusuf, Bolum.ORTOPEDI, "10:00");
        poliklinik.randevuOlustur(KaanKara, Bolum.DAHILIYE, "09:15");
        poliklinik.randevuOlustur(EmreCakır, Bolum.GOZ, "10:15");
        poliklinik.randevuOlustur(BeratYanikoglu, Bolum.DAHILIYE, "11:00");
        poliklinik.randevuOlustur(EmreCakır, Bolum.ORTOPEDI, "09:00");
        poliklinik.randevuOlustur(MuhammetYusuf, Bolum.DAHILIYE, "09:45");
        poliklinik.randevuOlustur(ErdemMetin, Bolum.GOZ, "08:45");
        poliklinik.randevuOlustur(KaanKara, Bolum.ORTOPEDI, "11:30");
        System.out.println("3 farklı bölümde toplam 10 randevu oluşturuldu.");

        Hasta kayitsizHasta = new Hasta(109999, "Omer Inanc Tokmak ", 1990);
        try {
            poliklinik.randevuOlustur(kayitsizHasta, Bolum.KBB, "14:00");
        } catch (IllegalArgumentException hata) {
            System.out.println("Beklenen hata yakalandı: " + hata.getMessage());
        }

        
        System.out.println();
        System.out.println("--- Poliklinik Yoğunluk Durumu (Çağrı Öncesi) ---");
        poliklinikDurumuYazdir(poliklinik);

        
        System.out.println();
        System.out.println("--- Hasta Çağırma ve Durum Güncelleme ---");
        Randevu dahiliyeCagrilan = poliklinik.siradakiniCagir(Bolum.DAHILIYE);
        Randevu ortopediCagrilan = poliklinik.siradakiniCagir(Bolum.ORTOPEDI);
        poliklinik.siradakiniCagir(Bolum.KBB);

        dahiliyeCagrilan.durumGuncelle(RandevuDurumu.TAMAMLANDI);
        ortopediCagrilan.durumGuncelle(RandevuDurumu.GELMEDI);
        System.out.println("Güncellenen randevu 1: " + dahiliyeCagrilan);
        System.out.println("Güncellenen randevu 2: " + ortopediCagrilan);

        try {
            dahiliyeCagrilan.durumGuncelle(RandevuDurumu.BEKLIYOR);
        } catch (IllegalStateException hata) {
            System.out.println("Beklenen hata yakalandı: " + hata.getMessage());
        }

        System.out.println();
        System.out.println("--- Poliklinik Yoğunluk Durumu (Çağrı Sonrası) ---");
        poliklinikDurumuYazdir(poliklinik);

        
        System.out.println();
        System.out.println("--- Randevular (Saate Göre Sıralı) ---");
        poliklinik.randevulariSiraliYazdir(new SaateGoreKarsilastirici());

        System.out.println();
        System.out.println("--- Randevular (Bölüm ve Saate Göre Sıralı) ---");
        poliklinik.randevulariSiraliYazdir(new BolumVeSaateGoreKarsilastirici());

       
        System.out.println();
        List<Hasta> hastaListesi = poliklinik.kayitliHastalariGetir();
        Yardimci.listeyiYazdir("--- Generic Yardimci: Kayıtlı Hastalar (List<Hasta>) ---", hastaListesi);

        System.out.println();
        List<Randevu> randevuListesi = poliklinik.randevulariGetir();
        Yardimci.listeyiYazdir("--- Generic Yardimci: Randevular Oluşturulma Sırasıyla (List<Randevu>) ---",
                randevuListesi);
    }

    private static void poliklinikDurumuYazdir(Poliklinik poliklinik) {
        Map<Bolum, Integer> bekleyenSayilari = poliklinik.bolumBazindaBekleyenSayisi();
        for (Bolum bolum : Bolum.values()) {
            int bekleyenSayisi = bekleyenSayilari.getOrDefault(bolum, 0);
            int tahminiDakika = poliklinik.tahminiBeklemeDakikasi(bolum);
            System.out.println("  " + bolum + ": " + bekleyenSayisi
                    + " bekleyen | Tahmini bekleme: " + tahminiDakika + " dk");
        }
        Bolum enKalabalik = poliklinik.enKalabalikBolum();
        System.out.println("  En kalabalık bölüm: " + (enKalabalik == null ? "Bekleyen yok" : enKalabalik));
    }
}
