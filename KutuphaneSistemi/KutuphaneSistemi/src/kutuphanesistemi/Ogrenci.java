package kutuphanesistemi;

import java.util.ArrayList;
import java.util.List;

public class Ogrenci {
    private String ad;
    private String soyad;
    private String numara;
    private int maxKota;
    private List<Kitap> oduncKitaplar;
    
    public Ogrenci(String ad, String soyad, String numara){
        this(ad, soyad, numara, 3);
    }
    
    public Ogrenci(String ad, String soyad, String numara, int maxKota){
        this.ad = ad;
        this.soyad = soyad;
        this.numara = numara;
        this.maxKota = maxKota;
        this.oduncKitaplar = new ArrayList<>();
    }
    
    public boolean kotaMusaitMi(){
        return oduncKitaplar.size() < maxKota;
    }
    
    public int kalanKota(){
        return maxKota - oduncKitaplar.size();
    }
    
    public void kitapEkle(Kitap kitap){
        if(!oduncKitaplar.contains(kitap)){
            oduncKitaplar.add(kitap);
        }
    }
    
    public void kitapCikar(Kitap kitap){
        oduncKitaplar.remove(kitap);
    }
    
    public String getAd(){return ad;}
    public String getSoyad(){return soyad;}
    public String getNumara(){return numara;}
    public int getMaxKota(){return maxKota;}
    public String getAdSoyad() { return ad + " " + soyad; }
    public List<Kitap> getOduncKitaplar() { return oduncKitaplar; }
    @Override
    public String toString(){
        return numara + " - " + ad + " - " + soyad + " (Kalan kota: " + kalanKota() + ")";
    }
}
