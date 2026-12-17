package Database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class  DbConnexion {

    static   Connection db = null ;
    static String url = "jdbc:mysql://"+ "localhost:3306/iage_jdbc_2027";
    static String password = "";
    static String user = "root";

    public static Connection getConnexion(){
        // String url = "jdbc:postgresql://"+ "localhost:5432/assurance";
        try {
            db = DriverManager.getConnection(url, user, password);
            System.out.println("Connecte");
        } catch (
                SQLException e) {
            throw new RuntimeException(e);
        }
        return db;
    }
}
