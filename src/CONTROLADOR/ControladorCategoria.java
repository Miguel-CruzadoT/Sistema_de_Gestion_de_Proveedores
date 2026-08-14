
package CONTROLADOR;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import MODELO.Conexion;
import MODELO.Categoria;
import javax.swing.JOptionPane;

public class ControladorCategoria {
    Connection cn = new Conexion().getConnection();
    
    public void agregar(Categoria c){
        String sql="INSERT INTO CATEGORIA(COD_CATEGORIA, NOMBRE, DESCRIPCION, OBSERVACIONES) VALUES (?,?,?,?)";
        
        try{
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1,c.getCodigo());
            ps.setString(2, c.getNombre());
            ps.setString(3,c.getDescp());
            ps.setString(4, c.getObs());
            ps.executeUpdate();
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void eliminar(String Codigo){
        String sql="DELETE FROM CATEGORIA WHERE COD_CATEGORIA=?";
        try{
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1, Codigo);
            ps.executeUpdate();
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
    }
    public void actualizar(Categoria c){
        String sql="UPDATE CATEGORIA SET NOMBRE=?,DESCRIPCION=?,OBSERVACIONES=? WHERE COD_CATEGORIA=?";
        try{
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1,c.getNombre());
            ps.setString(2,c.getDescp());
            ps.setString(3, c.getObs());
            ps.setString(4, c.getCodigo());
            ps.executeUpdate();
            
        }catch(Exception e){
            JOptionPane.showConfirmDialog(null, e.getMessage());
        }
    }
    public Categoria buscar(String Codigo){
        Categoria c= null;
        String sql="SELECT * FROM CATEGORIA WHERE COD_CATEGORIA=?";
        
        try{
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1,Codigo);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                c = new Categoria();
                c.setCodigo(rs.getString("COD_CATEGORIA"));
                c.setNombre(rs.getString("NOMBRE"));
                c.setDescp(rs.getString("DESCRIPCION"));
                c.setObs(rs.getString("OBSERVACIONES"));
            }
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return c;
    }
    
    public ArrayList<Categoria> listar(){
        ArrayList<Categoria> lista = new ArrayList<>();
        String sql ="SELECT * FROM CATEGORIA";
        
        try{
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()){
                Categoria c = new Categoria();
                c.setCodigo(rs.getString("COD_CATEGORIA"));
                c.setNombre(rs.getString("NOMBRE"));
                c.setDescp(rs.getString("DESCRIPCION"));
                c.setObs(rs.getString("OBSERVACIONES"));
                lista.add(c);
            }
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return lista;
    }
}
