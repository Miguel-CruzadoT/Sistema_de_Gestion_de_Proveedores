
package CONTROLADOR;


import MODELO.Conexion;
import MODELO.Proveedor;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class ControladorProveedor {
    
   Connection cn = new Conexion().getConnection();
   /*long ms = System.currentTimeMillis();*/

    public void agregar(Proveedor pr) {
         String sql = "INSERT INTO PROVEEDOR (COD_PROVEEDOR, NOMBRE, TELEFONO, CORREO, DIRECCION, RUC, OBSERVACIONES) VALUES (?,?,?,?,?,?,?)";
        try {
            PreparedStatement ps = cn.prepareStatement(sql);

            
            ps.setString(1, pr.getCodigo());
            ps.setString(2, pr.getNombre());
            ps.setString(3, pr.getTelefono());
            ps.setString(4, pr.getCorreo());
            ps.setString(5, pr.getDireccion());
            ps.setString(6, pr.getRuc());
            ps.setString(7, pr.getObservaciones());
            ps.executeUpdate();
             ps.close();
            
        } catch (Exception e) {
            System.out.println("Error en agregar: " + e.getMessage());
        }
    }

    public void eliminar(String codigo) {
        String sql = "DELETE FROM PROVEEDOR WHERE COD_PROVEEDOR=?";
        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1, codigo);
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error en eliminar: " + e.getMessage());
        }
    }

    
    public void actualizar(Proveedor pr) {
        String sql = "UPDATE PROVEEDOR SET NOMBRE=?,TELEFONO=?, CORREO=?, DIRECCION=?, RUC=?, OBSERVACIONES=? WHERE COD_PROVEEDOR=?"; 
        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            
            ps.setString(1, pr.getNombre());
            ps.setString(2, pr.getTelefono());
            ps.setString(3, pr.getCorreo());
            ps.setString(4, pr.getDireccion()); 
            ps.setString(5, pr.getRuc());
            ps.setString(6, pr.getObservaciones());
            ps.setString(7, pr.getCodigo());
            ps.executeUpdate();
            
        } catch (Exception e) {
            System.out.println("Error en actualizar: " + e.getMessage());
        }
    }

    public Proveedor buscar(String codigo) {
        Proveedor  pr = null;
        String sql = "SELECT * FROM PROVEEDOR WHERE COD_PROVEEDOR=?";
        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1, codigo);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                pr = new Proveedor();
                pr.setCodigo(rs.getString("COD_PROVEEDOR"));
                pr.setNombre(rs.getString("NOMBRE"));
                pr.setTelefono(rs.getString("TELEFONO"));
                pr.setCorreo(rs.getString("CORREO"));
                pr.setDireccion(rs.getString("DIRECCION"));
                pr.setRuc(rs.getString("RUC"));
                pr.setObservaciones(rs.getString("OBSERVACIONES"));
  
            }
        } catch (Exception e) {
            System.out.println("Error en buscar: " + e.getMessage());
        }
        return pr;
    }
    
    
    
    public ArrayList<Proveedor> listar() {
        ArrayList<Proveedor> lista = new ArrayList<>();
        String sql = "SELECT * FROM PROVEEDOR";
        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
            Proveedor pr = new Proveedor();
            pr.setCodigo(rs.getString("COD_PROVEEDOR"));
            pr.setNombre(rs.getString("NOMBRE"));
            pr.setTelefono(rs.getString("TELEFONO"));     
            pr.setCorreo(rs.getString("CORREO"));         
            pr.setDireccion(rs.getString("DIRECCION"));   
            pr.setFechaRegistro(rs.getString("FECHA_REGISTRO"));
            pr.setRuc(rs.getString("RUC"));               
            pr.setObservaciones(rs.getString("OBSERVACIONES"));
            
             lista.add(pr);
            
            
            
            }
        } catch (Exception e) {
            System.out.println("Error en listar: " + e.getMessage());
        }
        return lista;
    }   
}
