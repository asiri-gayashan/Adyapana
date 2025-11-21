package Model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class DBCONN {

    private static final String  USERNAME = "root";
    private static final String  PASSWORD = "";
    private static final String  DATABASE = "adyapana_db";
    
    static Connection CONNECTION;

    private static Statement createConn() throws Exception {
        
        if(CONNECTION == null){
              Class.forName("com.mysql.cj.jdbc.Driver");
              CONNECTION = DriverManager.getConnection("jdbc:mysql://localhost:3306/" + DATABASE, USERNAME, PASSWORD);
        }
        Statement statement = CONNECTION.createStatement();
        return statement;
    }
    
    public static void iud(String Q){
        try {
            createConn().executeUpdate(Q);
        } catch (Exception e) {
        
            e.printStackTrace();
        
        }
        
    }
    
   public static ResultSet search(String Q) throws Exception {

        return createConn().executeQuery(Q);

    }

    
    
    
    

}
