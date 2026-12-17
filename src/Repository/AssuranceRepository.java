package Repository;


import Database.DbConnexion;
import entity.Assurance;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AssuranceRepository {

    public void insert(Assurance assurance){

        try {
            Connection db = DbConnexion.getConnexion();
            PreparedStatement ps = db.prepareStatement("INSERT INTO assurance(nomclient, numero, montant)" +
                    " values (?, ?, ?) ");
            ps.setString(1,assurance.getNomClient());
            ps.setString(2,assurance.getNumero());
            ps.setInt(3,assurance.getMontant());
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    public void delete(int id){
        try {
            Connection db = DbConnexion.getConnexion();
            PreparedStatement ps = db.prepareStatement("DELETE FROM assurance where id = ?");
            ps.setInt(1,id);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }


    public List<Assurance> getAll(){
         List<Assurance> tab_assurances = new ArrayList<>();
        try {
            Connection db = DbConnexion.getConnexion();
            PreparedStatement ps = db.prepareStatement("" +
                    "SELECT * FROM assurance");
           ResultSet resultat =  ps.executeQuery(); // venant de la BD

           while(resultat.next()){
                Assurance a = new Assurance();
                a.setId(resultat.getInt("id"));
                a.setNomClient(resultat.getString("nomclient"));
                a.setNumero(resultat.getString("numero"));
                a.setMontant(resultat.getInt("montant"));
                tab_assurances.add(a);
           }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return tab_assurances;
    }

    public Assurance getById(int id){
        Assurance a = new Assurance();
        try {
            Connection db = DbConnexion.getConnexion();
            PreparedStatement ps = db.prepareStatement("" +
                    "SELECT * FROM assurance where  id = ?");
            ps.setInt(1,id);
            ResultSet resultat =  ps.executeQuery(); // venant de la BD

            if(resultat.next()){
                a.setId(resultat.getInt("id"));
                a.setNomClient(resultat.getString("nomclient"));
                a.setNumero(resultat.getString("numero"));
                a.setMontant(resultat.getInt("montant"));

            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return  a;
    }

    public void update(Assurance assurance){
        try {
            Connection db = DbConnexion.getConnexion();
            PreparedStatement ps = db.prepareStatement("UPDATE assurance set nomclient = ? , numero = ?, montant = ? " +
                    "WHERE id = ?");

            ps.setString(1,assurance.getNomClient());
            ps.setString(2,assurance.getNumero());
            ps.setInt(3,assurance.getMontant());
            ps.setInt(4,assurance.getId());
            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            throw new RuntimeException(e);
        }

    }
}
