package okys.pattern;

public class BildirimServisi implements OduncObserver {
    @Override
    public void guncelle(String mesaj) {
        System.out.println("[BILDIRIM] " + mesaj);
    }
}