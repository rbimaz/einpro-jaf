package lectures.pro.banking.oo;

public class Apfel extends Obst{
    private String name;
    private String farbe;
    @Override
    public String getName() {
        return name;
    }
    public Apfel(){
        this.name="Apfel";
        this.farbe="rot";
    }

    @Override
    public String getFarbe() {
        return farbe;
    }
}
