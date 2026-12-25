package kutuphanesistemi;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class OduncKaydi {
    private Ogrenci ogrenci;
    private Kitap kitap;
    private String islemTuru; // "ÖDÜNÇ VERİLDİ" veya "İADE ALINDI"
    private LocalDateTime tarihSaat;

    public OduncKaydi(Ogrenci ogrenci, Kitap kitap, String islemTuru) {
        this.ogrenci = ogrenci;
        this.kitap = kitap;
        this.islemTuru = islemTuru;
        this.tarihSaat = LocalDateTime.now();
    }

    public String satirFormatla() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("HH:mm:ss");
        return String.format("[%s] %s | Kitap: %s (%s) | Öğrenci: %s - %s",
                tarihSaat.format(fmt),
                islemTuru,
                kitap.getKitapAdi(),
                kitap.getKategori(),
                ogrenci.getNumara(),
                ogrenci.getAdSoyad());
    }

    public Ogrenci getOgrenci() {
        return ogrenci;
    }

    public Kitap getKitap() {
        return kitap;
    }

    public String getIslemTuru() {
        return islemTuru;
    }

    public LocalDateTime getTarihSaat() {
        return tarihSaat;
    }
}