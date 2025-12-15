package lectures.pro.banking.oo;

public class Beleg {

    private int belegNummer;

    private static int counter = 10000;

    public Beleg(){
        belegNummer = counter;
        counter++;

    }
    public int getBelegNummer(){
        return belegNummer;
    }
}
