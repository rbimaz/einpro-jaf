package lectures.pro.banking.samples;

import lectures.pro.banking.interfaces.Konto;
import lectures.pro.banking.oo.Apfel;
import lectures.pro.banking.accounts.*;
import lectures.pro.banking.oo.Beleg;

import java.util.ArrayList;

public class App {
    public static void main(String[] args) {

        /*Sparkonto spar = new Sparkonto();
        spar.setBalance(1000);
        spar.withdraw(1000);
        System.out.println("Guthaben ist jetzt ="+ spar.getBalance());*/

        Student student1 = new Student("Max", "Meyer");
        System.out.println("Vorname ist=" +student1.getFirstName());

        Student student2 = new Student("Max", "Meyer", "max.meyer@mail.de");
        System.out.println("Email ist=" +student2.getEmail());

        //lectures.pro.banking.interfaces.Konto Konto = new Konto();

        Kreis meinKreis = new Kreis(10);
        System.out.println("Fläche des Kreises ist="+ meinKreis.getFlaeche());

        Apfel meinApfel = new Apfel();
        System.out.println("Mein Apfel ist =" +meinApfel.getFarbe());

        GiroKonto gKonto1 = new GiroKonto();
        GiroKonto gKonto2 = new GiroKonto();

        System.out.println("Kontoinfos="+ gKonto1.getBankName());
        System.out.println("Kontoinfos="+ gKonto2.getBankName());

        Beleg beleg1 = new Beleg();
        System.out.println("Beleg hat die Nummer= " + beleg1.getBelegNummer());

        Beleg beleg2 = new Beleg();
        System.out.println("Beleg hat die Nummer= " + beleg2.getBelegNummer());

        ArrayList<Beleg> belegeList = new ArrayList<Beleg>();
        belegeList.add(beleg1);
        belegeList.add(beleg2);
        System.out.println("Die liste enthält Belege= " + belegeList.size());

        ArrayList<GiroKonto> giroKontos = new ArrayList<GiroKonto>();
        giroKontos.add(gKonto1);
        giroKontos.add(gKonto2);


    }
}
