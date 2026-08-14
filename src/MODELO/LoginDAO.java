package MODELO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import MODELO.Conexion;
import Hash.Hashadmin;

public class LoginDAO {
    
    public boolean validar(String correo, String passInp){
        try{
            String sql ="SELECT PASS FROM EMPLEADO WHERE EMAIL=?";
            Conexion conx = new Conexion();
            Connection con= conx.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, correo);
            
            ResultSet rs = ps.executeQuery();
            
            if(rs.next()){
                String passwordBD = rs.getString("PASS");
                
                String hashInput = Hashadmin.generarHash(passInp);
                return hashInput.equals(passwordBD);
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        return false;
    }
}
