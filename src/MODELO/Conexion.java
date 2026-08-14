
package MODELO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    
    
    Connection con;

    public Connection getConnection() {
        try {
            
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");

           
            String url = "jdbc:sqlserver://localhost:1433;"
                       + "databaseName=BODEGA;"
                       + "encrypt=false;"
                       + "trustServerCertificate=true;";

            con = DriverManager.getConnection(url, "sa", "1234");
            return con;

        } catch (ClassNotFoundException e) {
            System.out.println("Se conecto la base de datos de manera correcta . " + e.toString());
        } catch (SQLException e) {
            System.out.println("Error al conectar la base de datos, Error:" + e.toString());
        }
        return null;
    
}
}

