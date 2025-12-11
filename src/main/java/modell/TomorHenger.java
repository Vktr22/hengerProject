package modell;

public class TomorHenger extends MertaniHenger{

    private double fajSuly;

    public TomorHenger(double sugar, double magassag, double fajSuly) {
        super(sugar, magassag); //ős
        this.fajSuly = fajSuly;
    }

    public TomorHenger(double sugar, double magassag) {
        super(sugar, magassag);
    }
}
