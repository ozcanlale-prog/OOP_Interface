package kutuphanesistemi;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        KutuphaneYoneticisi yoneticisi = new KutuphaneYoneticisi();

        // Test verileri
        yoneticisi.ogrenciEkle("Melek", "Başer", "25020091010");
        yoneticisi.ogrenciEkle("Kevser", "Saklama", "25020091095");
        yoneticisi.kitapEkle("Suç ve Ceza", "Roman");
        yoneticisi.kitapEkle("Veri Yapıları", "Bilgisayar");
        yoneticisi.kitapEkle("Nutuk", "Tarih");

        SwingUtilities.invokeLater(() -> {
            new AnaSayfa(yoneticisi).setVisible(true);
        });
    }
}