package okys.pattern;

import java.util.HashMap;
import java.util.Map;
import okys.model.Kitap;
import okys.model.Kullanici;

public class KutuphaneMerkezi {
    private static KutuphaneMerkezi instance;
    private final Map<String, Kitap> kitaplar = new HashMap<>();
    private final Map<String, Kullanici> kullanicilar = new HashMap<>();

    private KutuphaneMerkezi() {}

    public static synchronized KutuphaneMerkezi getInstance() {
        if (instance == null) {
            instance = new KutuphaneMerkezi();
        }
        return instance;
    }

    public void kitapEkle(Kitap kitap) { kitaplar.put(kitap.getIsbn(), kitap); }
    public void kullaniciEkle(Kullanici k) { kullanicilar.put(k.getId(), k); }
    public Kitap kitapGetir(String isbn) { return kitaplar.get(isbn); }
    public Kullanici kullaniciGetir(String id) { return kullanicilar.get(id); }
}