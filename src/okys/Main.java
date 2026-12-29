package okys;

import okys.model.Kitap;
import okys.model.Kullanici;
import okys.pattern.AkademisyenCezaStratejisi;
import okys.pattern.BildirimServisi;
import okys.pattern.KutuphaneMerkezi;
import okys.pattern.KullaniciFactory;
import okys.pattern.OgrenciCezaStratejisi;
import okys.service.OduncServisi;

public class Main {
    public static void main(String[] args) {
        KutuphaneMerkezi merkez = KutuphaneMerkezi.getInstance();
        merkez.kitapEkle(new Kitap("ISBN-01", "Clean Code"));
        merkez.kitapEkle(new Kitap("ISBN-02", "Design Patterns"));

        Kullanici ogrenci = KullaniciFactory.olustur("OGRENCI", "U1", "Baris Kalkuz");
        Kullanici akademisyen = KullaniciFactory.olustur("AKADEMISYEN", "U2", "Dr. Efe Piskin");
        merkez.kullaniciEkle(ogrenci);
        merkez.kullaniciEkle(akademisyen);

        OduncServisi servis = new OduncServisi();
        servis.aboneEkle(new BildirimServisi());

        servis.oduncVer("U1", "ISBN-01");
        servis.iadeAl("U1", "ISBN-01", 3, new OgrenciCezaStratejisi());

        servis.oduncVer("U2", "ISBN-02");
        servis.iadeAl("U2", "ISBN-02", 3, new AkademisyenCezaStratejisi());
    }
}