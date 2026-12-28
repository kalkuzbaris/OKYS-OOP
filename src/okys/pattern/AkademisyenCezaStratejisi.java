package okys.pattern;

public class AkademisyenCezaStratejisi implements CezaStratejisi {
    @Override
    public double hesapla(int gecikmeGun) {
        return Math.max(0, gecikmeGun) * 1.0;
    }
}