package modell;

public class LyukasHenger extends TomorHenger{
    private double falVast;

    public LyukasHenger(double sugar, double magassag, double fajSuly, double falVast) {
        super(sugar, magassag, fajSuly);
        this.falVast = falVast;
    }

    public LyukasHenger(double sugar, double magassag, double falVast) {
        super(sugar, magassag, 1);
        //this.falVast = falVast;
    }

    @Override
    public double terfogat() {
        MertaniHenger belso = new MertaniHenger(this.getSugar()-this.falVast, this.getMagassag());
        return super.terfogat();
    }

    @Override
    public String toString() {
        return "LyukasHenger{" +
                "sugar= "+getSugar()+
                "magassag= "+getMagassag()+
                "fajSuly= "+getFajSuly()+
                "falVast=" + falVast +
                '}';
    }
}
