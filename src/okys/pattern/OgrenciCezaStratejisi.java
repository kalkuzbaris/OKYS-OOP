package okys.pattern;

public class OgrenciCezaStratejisi implements CezaStratejisi {
    @Override
    public double hesapla(int gecikmeGun) {
        return Math.max(0, gecikmeGun) * 2.5;
    }
}