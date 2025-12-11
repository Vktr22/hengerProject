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
    public String toString() {
        return "LyukasHenger{" +
                "falVast=" + falVast +
                '}';
    }
}
