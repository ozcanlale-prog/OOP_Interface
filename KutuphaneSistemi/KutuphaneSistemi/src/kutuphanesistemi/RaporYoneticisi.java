package kutuphanesistemi;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;

public class RaporYoneticisi {

    public String gunlukRaporOlustur(KutuphaneYoneticisi yoneticisi) {
        LocalDate bugun = LocalDate.now();
        String dosyaAdi = "gunluk_rapor_" + bugun + ".txt";
        File dosya = new File(dosyaAdi);

        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(dosya, StandardCharsets.UTF_8))) {

            writer.write("==========================================");
            writer.newLine();
            writer.write("ONLINE KÜTÜPHANE - GÜNÜN RAPORU");
            writer.newLine();
            writer.write("Tarih: " + bugun);
            writer.newLine();
            writer.write("==========================================");
            writer.newLine();
            writer.newLine();

            writer.write("--- GÜN İÇİNDE YAPILAN İŞLEMLER ---");
            writer.newLine();
            if (yoneticisi.getGunlukIslemler().isEmpty()) {
                writer.write("Bugün henüz ödünç veya iade işlemi yapılmadı.");
                writer.newLine();
            } else {
                for (OduncKaydi kayit : yoneticisi.getGunlukIslemler()) {
                    writer.write(kayit.satirFormatla());
                    writer.newLine();
                }
            }

            writer.newLine();
            writer.write("--- MEVCUT KİTAP DURUMLARI ---");
            writer.newLine();
            for (Kitap k : yoneticisi.getKitaplar()) {
                writer.write("- " + k.getKitapAdi() + " (" + k.getKategori() + ") -> " + k.durumMetni());
                writer.newLine();
            }

            writer.newLine();
            writer.write("--- ÖĞRENCİ KOTA DURUMLARI ---");
            writer.newLine();
            for (Ogrenci o : yoneticisi.getOgrenciler()) {
                writer.write("- " + o.getNumara() + " | " + o.getAdSoyad()
                        + " | Kalan Kota: " + o.kalanKota() + "/" + o.getMaxKota()
                        + " | Üzerindeki Kitap Sayısı: " + o.getOduncKitaplar().size());
                writer.newLine();
            }

            return "Rapor oluşturuldu: " + dosya.getAbsolutePath();
        } catch (IOException e) {
            return "Rapor oluşturulurken hata oluştu: " + e.getMessage();
        }
    }
}