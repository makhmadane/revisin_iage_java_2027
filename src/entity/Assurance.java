package entity;

public class Assurance {

    //attributs
    protected int id;
    protected String nomClient;
    protected String numero;
    protected int montant;
    public static int compteur = 0;

    //constructeur
    public Assurance(String numero, String nomClient, int montant){
        this.nomClient = nomClient;
        this.numero = numero;
        this.montant = montant;
        this.compteur++;

    }

    public Assurance(){
        this.compteur++;
    }


    //methodes

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNomClient(String nomClient){
        this.nomClient = nomClient;
    }

    public String getNomClient(){
        return  this.nomClient;
    }

    public void setMontant(int montant){
        if(montant<=1000000){
            this.montant = montant;
        }
    }

    public int getMontant(){
        return  this.montant ;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }



    @Override
    public String toString() {
        return "entity.Assurance{" +
                "nomClient='" + nomClient + '\'' +
                ", numero='" + numero + '\'' +
                ", montant=" + montant +
                '}';
    }


    //public abstract double calculPrime();

}
