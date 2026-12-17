import Database.DbConnexion;
import Repository.AssuranceRepository;
import entity.Assurance;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        AssuranceRepository assuranceRepository = new AssuranceRepository();
        /*Assurance a = new Assurance();
        a.setNomClient("Ibou");
        a.setNumero("45666");
        a.setMontant(45666);

        assuranceRepository.insert(a);*/

      /* List<Assurance> tab =  assuranceRepository.getAll();

       for (Assurance a : tab){

           System.out.println(a.toString());
       }*/
        Assurance a = assuranceRepository.getById(7);
        a.setMontant(2000000);
        a.setNomClient("IAGE");

        assuranceRepository.update(a);


    }
}