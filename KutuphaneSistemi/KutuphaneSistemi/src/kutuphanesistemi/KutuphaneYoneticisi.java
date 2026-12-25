package kutuphanesistemi;

import java.util.ArrayList;
import java.util.List;

public class KutuphaneYoneticisi {
    private List<Ogrenci> ogrenciler;
    private List<Kitap> kitaplar;
    private List<OduncKaydi> gunlukIslemler;

    public KutuphaneYoneticisi() {
        this.ogrenciler = new ArrayList<>();
        this.kitaplar = new ArrayList<>();
        this.gunlukIslemler = new ArrayList<>();
    }

    public String ogrenciEkle(String ad, String soyad, String numara) {
        if (ad == null || ad.trim().isEmpty() ||
            soyad == null || soyad.trim().isEmpty() || // isEmpty() --> String girdisi olup olmadığını kontrol eder trim+isEmpty
            numara == null || numara.trim().isEmpty()) {
            return "Lütfen Ad, Soyad ve Numara alanlarını doldurun.";
        }

        if (ogrenciBul(numara.trim()) != null) { // trim() --> baştaki ve sondaki boşlukları görmezden gelir
            return "Bu öğrenci numarasına sahip kayıt zaten var.";
        }

        ogrenciler.add(new Ogrenci(ad.trim(), soyad.trim(), numara.trim()));
        return "Öğrenci başarıyla eklendi.";
    }

    public Ogrenci ogrenciBul(String numara) {
        for (Ogrenci o : ogrenciler) {
            if (o.getNumara().equalsIgnoreCase(numara.trim())) {// equalsIgnoreCase() --> Büyük küçük ayırt etmeden kontrol eder
                return o;
            }
        }
        return null;
    }

    public String kitapEkle(String kitapAdi, String kategori) {// Kitap ekleme
        if (kitapAdi == null || kitapAdi.trim().isEmpty() ||
            kategori == null || kategori.trim().isEmpty()) {
            return "Lütfen Kitap Adı ve Kategori alanlarını doldurun.";
        }

        if (kitapBul(kitapAdi) != null) {
            return "Bu isimde bir kitap zaten var.";
        }

        kitaplar.add(new Kitap(kitapAdi, kategori));
        return "Kitap başarıyla eklendi.";
    }

    public Kitap kitapBul(String kitapAdi) { // --> kitabı arama
        for (Kitap k : kitaplar) {  // kitapları açıyor sırayla
            if (k.getKitapAdi().equalsIgnoreCase(kitapAdi.trim())) {// Doğruluk testi
                return k;
            }
        }
        return null;
    }

    public List<Kitap> kitapAra(String anahtar) {
        if (anahtar == null || anahtar.trim().isEmpty()) {
            return new ArrayList<>(kitaplar);
        }

        String q = anahtar.trim().toLowerCase();
        List<Kitap> sonuc = new ArrayList<>();
        for (Kitap k : kitaplar) {
            if (k.getKitapAdi().toLowerCase().contains(q) ||
                k.getKategori().toLowerCase().contains(q)) {
                sonuc.add(k);
            }
        }
        return sonuc;
    }

    public List<Kitap> musaitKitaplariGetir() {
        List<Kitap> liste = new ArrayList<>();
        for (Kitap k : kitaplar) {
            if (!k.isOduncteMi()) {
                liste.add(k);
            }
        }
        return liste;
    }

    public List<Kitap> odunctekiKitaplariGetir() {
        List<Kitap> liste = new ArrayList<>();
        for (Kitap k : kitaplar) {
            if (k.isOduncteMi()) {
                liste.add(k);
            }
        }
        return liste;
    }

    public String kitapOduncVer(String ogrenciNo, String kitapAdi) {
        Ogrenci ogrenci = ogrenciBul(ogrenciNo);
        if (ogrenci == null) {
            return "Öğrenci bulunamadı.";
        }

        Kitap kitap = kitapBul(kitapAdi);
        if (kitap == null) {
            return "Kitap bulunamadı.";
        }

        if (kitap.isOduncteMi()) {
            return "Bu kitap şu an ödünçte (" + kitap.durumMetni() + ").";
        }

        if (!ogrenci.kotaMusaitMi()) {
            return ogrenci.getAdSoyad() + " öğrencisinin ödünç kotası (" + ogrenci.getMaxKota() + ") dolu.";
        }

        kitap.setOduncteMi(true);
        kitap.setEmanetAlan(ogrenci);
        ogrenci.kitapEkle(kitap);
        gunlukIslemler.add(new OduncKaydi(ogrenci, kitap, "ÖDÜNÇ VERİLDİ"));

        return "Kitap ödünç verildi. Kalan kota: " + ogrenci.kalanKota();
    }

    public String kitapIadeAl(String kitapAdi) {
        Kitap kitap = kitapBul(kitapAdi);
        if (kitap == null) {
            return "Kitap bulunamadı.";
        }

        if (!kitap.isOduncteMi() || kitap.getEmanetAlan() == null) {
            return "Bu kitap zaten ödünçte değil.";
        }

        Ogrenci ogrenci = kitap.getEmanetAlan();
        ogrenci.kitapCikar(kitap);
        kitap.setOduncteMi(false);
        kitap.setEmanetAlan(null);
        gunlukIslemler.add(new OduncKaydi(ogrenci, kitap, "İADE ALINDI"));

        return "Kitap iade alındı (" + ogrenci.getAdSoyad() + ").";
    }

    public List<Ogrenci> getOgrenciler() {
        return ogrenciler;
    }

    public List<Kitap> getKitaplar() {
        return kitaplar;
    }

    public List<OduncKaydi> getGunlukIslemler() {
        return gunlukIslemler;
    }
}