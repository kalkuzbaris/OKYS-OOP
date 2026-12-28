package okys.pattern;

import okys.model.Akademisyen;
import okys.model.Kullanici;
import okys.model.Ogrenci;

public class KullaniciFactory {
    public static Kullanici olustur(String tip, String id, String adSoyad) {
        return switch (tip.toUpperCase()) {
            case "OGRENCI" -> new Ogrenci(id, adSoyad);
            case "AKADEMISYEN" -> new Akademisyen(id, adSoyad);
            default -> throw new IllegalArgumentException("Gecersiz kullanici tipi: " + tip);
        };
    }
}