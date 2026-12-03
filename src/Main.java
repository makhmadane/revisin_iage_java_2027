//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

      /*  Assurance a1 = new Assurance();
        a1.setNomClient("Amadou");
        a1.setMontant(2000000);
        a1.setNumero("AZ6554");

        System.out.println(a1);

        Assurance a2 = new Assurance();
        a2.setNomClient("Awa");
        a2.setMontant(10000);
        a2.setNumero("AZ6554");
        System.out.println(a2.toString());


        Assurance a3 = new Assurance("Ibou", "AZ499", 2000);
        System.out.println(a3.toString());

        System.out.println(Assurance.compteur);*/

        Assurance[] tab = new Assurance[3];


        AssuranceAuto a1 = new AssuranceAuto();
        a1.setNomClient("Amadou");
        a1.setMontant(2000000);
        a1.setNumero("AZ6554");
        a1.setBonus(5.5);
        a1.setPuissance(10);
        a1.setImmat("AZ343QA");



        AssuranceAuto a2 = new AssuranceAuto("AZ456RT",15,  6.0, "14785", "Awa", 1000);


        tab[0] = a1;
        tab[1] = a2;

        AssuranceHabitat a3 = new AssuranceHabitat();
        a3.setNomClient("Amadou");
        a3.setMontant(2000000);
        a3.setNumero("AZ6554");
        a3.setSuperficie(250);
        a3.setAdresse("DK");

        tab[2] = a3;

        for (int i = 0; i <3 ; i++) {
            if(tab[i] instanceof AssuranceAuto){
                System.out.println(tab[i].toString());
            }

        }


    }
}