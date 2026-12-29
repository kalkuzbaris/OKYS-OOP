package okys.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import okys.model.Kitap;
import okys.model.Kullanici;
import okys.pattern.CezaStratejisi;
import okys.pattern.KutuphaneMerkezi;
import okys.pattern.OduncObserver;

public class OduncServisi {
    private final List<OduncObserver> gozlemciler = new ArrayList<>();
    private final Map<String, Integer> aktifOduncSayisi = new HashMap<>();

    public void aboneEkle(OduncObserver observer) {
        gozlemciler.add(observer);
    }

    private void haberVer(String mesaj) {
        for (OduncObserver o : gozlemciler) {
            o.guncelle(mesaj);
        }
    }

    public boolean oduncVer(String kullaniciId, String isbn) {
        KutuphaneMerkezi merkez = KutuphaneMerkezi.getInstance();
        Kullanici k = merkez.kullaniciGetir(kullaniciId);
        Kitap kitap = merkez.kitapGetir(isbn);

        if (k == null || kitap == null || !kitap.isMusait()) {
            haberVer("Odunc islemi basarisiz: kayit veya musaitlik hatasi.");
            return false;
        }

        int mevcut = aktifOduncSayisi.getOrDefault(kullaniciId, 0);
        if (mevcut >= k.getOduncLimiti()) {
            haberVer(k.getAdSoyad() + " odunc limitine ulasti.");
            return false;
        }

        kitap.setMusait(false);
        aktifOduncSayisi.put(kullaniciId, mevcut + 1);
        haberVer(k.getAdSoyad() + " -> '" + kitap.getBaslik() + "' (" + k.getGunLimiti() + " gun) odunc aldi.");
        return true;
    }

    public double iadeAl(String kullaniciId, String isbn, int gecikmeGun, CezaStratejisi strateji) {
        KutuphaneMerkezi merkez = KutuphaneMerkezi.getInstance();
        Kitap kitap = merkez.kitapGetir(isbn);
        if (kitap != null) {
            kitap.setMusait(true);
        }
        int mevcut = aktifOduncSayisi.getOrDefault(kullaniciId, 1);
        aktifOduncSayisi.put(kullaniciId, Math.max(0, mevcut - 1));

        double ceza = strateji.hesapla(gecikmeGun);
        haberVer("Iade alindi (" + isbn + "), gecikme cezasi: " + ceza + " TL");
        return ceza;
    }
}