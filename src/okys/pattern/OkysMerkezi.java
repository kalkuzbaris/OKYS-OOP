package okys.pattern;

import java.util.ArrayList;
import java.util.List;

public class OkysMerkezi {
    private static OkysMerkezi instance;
    private final List<String> kayitlar = new ArrayList<>();

    private OkysMerkezi() {}

    public static synchronized OkysMerkezi getInstance() {
        if (instance == null) {
            instance = new OkysMerkezi();
        }
        return instance;
    }

    public void kayitEkle(String kayit) {
        kayitlar.add(kayit);
    }

    public List<String> getKayitlar() {
        return kayitlar;
    }
}