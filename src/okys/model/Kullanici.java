package okys.model;

public abstract class Kullanici {
    private final String id;
    private final String adSoyad;

    protected Kullanici(String id, String adSoyad) {
        this.id = id;
        this.adSoyad = adSoyad;
    }

    public String getId() { return id; }
    public String getAdSoyad() { return adSoyad; }

    public abstract String getTip();
    public abstract int getOduncLimiti();
    public abstract int getGunLimiti();
}