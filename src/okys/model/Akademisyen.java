package okys.model;

public class Akademisyen extends Kullanici {
    public Akademisyen(String id, String adSoyad) {
        super(id, adSoyad);
    }

    @Override public String getTip() { return "AKADEMISYEN"; }
    @Override public int getOduncLimiti() { return 6; }
    @Override public int getGunLimiti() { return 30; }
}