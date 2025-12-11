package modell;

public class TomorHenger extends MertaniHenger{

    private double fajSuly;

    public TomorHenger(double sugar, double magassag, double fajSuly) {
        super(sugar, magassag); //ős
        this.fajSuly = fajSuly;
    }

    public TomorHenger(double sugar, double magassag) {
        this(sugar, magassag, 1);   //ITT CSAK THIS-T LEHET, NEM SUPERT mert itt az osztályon bellülit hívja, a super meg az őst
    }

    public double getFajSuly() {
        return fajSuly;
    }

    public double suly(){
       return fajSuly*terfogat();
    }

    /*
     @Override
    public String toString() {
        return "TomorHenger{" +
                "fajSuly=" + fajSuly +
                '}';
    }
    --------ez volt, ez lett:
    * */
    @Override
    public String toString() {
        return "TomorHenger{" +
                "fajSuly=" + fajSuly +
                '}';
    }
}
