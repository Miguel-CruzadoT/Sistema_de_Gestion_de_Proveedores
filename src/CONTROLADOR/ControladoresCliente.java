package CONTROLADOR;

import MODELO.Cliente;
import java.util.ArrayList;
import java.sql.Connection;
import CONTROLADOR.ControladoresCliente;
import MODELO.Conexion;
import java.sql.ResultSet;
import java.util.List;
import java.sql.Statement;
import java.sql.PreparedStatement;

public class ControladoresCliente {

  
   Connection cn = new Conexion().getConnection();

    public void agregar(Cliente c) {
        String sql = "INSERT INTO CLIENTE VALUES (?,?,?,?,?,?,?,?)";
        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1, c.getCodigo());
            ps.setString(2, c.getNombre());
            ps.setString(3, c.getApellidos());
            ps.setString(4, c.getSexo());
            ps.setString(5, c.getDni());
            ps.setString(6, c.getTelefono());
            ps.setString(7, c.getDireccion());
            ps.setString(8, c.getObservaciones());
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error en agregar: " + e.getMessage());
        }
    }

    public void eliminar(String codigo) {
        String sql = "DELETE FROM CLIENTE WHERE COD_CLIENTE=?";
        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1, codigo);
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error en eliminar: " + e.getMessage());
        }
    }

    public void actualizar(Cliente c) {
        String sql = "UPDATE CLIENTE SET NOMBRES=?, APELLIDOS=?, SEXO=?, DNI=?, TELEFONO=?, DIRECCION=?, OBSERVACIONES=? WHERE COD_CLIENTE=?"; 
        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            
            ps.setString(1, c.getNombre());
            ps.setString(2, c.getApellidos());
            ps.setString(3, c.getSexo());
            ps.setString(4, c.getDni());
            ps.setString(5, c.getTelefono());
            ps.setString(6, c.getDireccion());
            ps.setString(7, c.getObservaciones());
            ps.setString(8, c.getCodigo());
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error en actualizar: " + e.getMessage());
        }
    }

    public Cliente buscar(String codigo) {
        Cliente c = null;
        String sql = "SELECT * FROM CLIENTE WHERE COD_CLIENTE=?";
        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1, codigo);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                c = new Cliente();
                c.setCodigo(rs.getString("COD_CLIENTE"));
                c.setNombre(rs.getString("NOMBRES"));
                c.setApellidos(rs.getString("APELLIDOS"));
                c.setSexo(rs.getString("SEXO"));
                c.setDni(rs.getString("DNI"));
                c.setTelefono(rs.getString("TELEFONO"));
                c.setDireccion(rs.getString("DIRECCION"));
                c.setObservaciones(rs.getString("OBSERVACIONES"));
            }
        } catch (Exception e) {
            System.out.println("Error en buscar: " + e.getMessage());
        }
        return c;
    }
    
    public ArrayList<Cliente> listar() {
        ArrayList<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM CLIENTE";
        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Cliente c = new Cliente();
                c.setCodigo(rs.getString("COD_CLIENTE"));
                c.setNombre(rs.getString("NOMBRES"));
                c.setApellidos(rs.getString("APELLIDOS"));
                c.setSexo(rs.getString("SEXO"));
                c.setDni(rs.getString("DNI"));
                c.setTelefono(rs.getString("TELEFONO"));
                c.setDireccion(rs.getString("DIRECCION"));
                c.setObservaciones(rs.getString("OBSERVACIONES"));
                lista.add(c);
            }
        } catch (Exception e) {
            System.out.println("Error en listar: " + e.getMessage());
        }
        return lista;
    }
    
    
    
    
    
    
    
    
    
    
    
    
 }
  
