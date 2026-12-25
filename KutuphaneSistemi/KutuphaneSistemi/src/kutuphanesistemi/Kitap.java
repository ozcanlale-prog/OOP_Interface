
package kutuphanesistemi;


public class Kitap {
    private String kitapAdi;
    private String kategori;
    private boolean oduncteMi;
    private Ogrenci emanetAlan; 
    
    public Kitap(String kitapAdi, String kategori) {
        this.kitapAdi = kitapAdi.trim();
        this.kategori = kategori.trim();
        this.oduncteMi = false;
        this.emanetAlan = null;
    }
    
    public String durumMetni() {
        if (oduncteMi && emanetAlan != null) {
            return "Kime: " + emanetAlan.getAdSoyad() + " (" + emanetAlan.getNumara() + ")";
        }
        return "Müsait";
    }
    
    public String getKitapAdi() {
        return kitapAdi;
    }

    public String getKategori() {
        return kategori;
    }

    public boolean isOduncteMi() {
        return oduncteMi;
    }

    public void setOduncteMi(boolean oduncteMi) {
        this.oduncteMi = oduncteMi;
    }

    public Ogrenci getEmanetAlan() {
        return emanetAlan;
    }

    public void setEmanetAlan(Ogrenci emanetAlan) {
        this.emanetAlan = emanetAlan;
    }

    @Override
    public String toString() {
        return kitapAdi + " [" + kategori + "] - " + durumMetni();
    }
}
