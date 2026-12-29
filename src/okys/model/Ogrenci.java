package okys.model;

public class Ogrenci extends Kullanici {
    public Ogrenci(String id, String adSoyad) {
        super(id, adSoyad);
    }

    @Override public String getTip() { return "OGRENCI"; }
    @Override public int getOduncLimiti() { return 3; }
    @Override public int getGunLimiti() { return 14; }
}