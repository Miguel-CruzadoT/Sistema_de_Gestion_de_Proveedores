package CONTROLADOR;

import MODELO.Producto;
import MODELO.Conexion;
import java.util.ArrayList;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ControladorProducto {
    Connection cn = new Conexion().getConnection();

    public void agregar(Producto p) {
        String sql = "INSERT INTO PRODUCTO (COD_PRODUCTO, NOMBRE, PRECIO, DESCRIPCION, OBSERVACIONES) VALUES (?,?,?,?,?)";
        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1, p.getCodigo());
            ps.setString(2, p.getNombre());
            ps.setDouble(3, p.getPrecio());
            ps.setString(4, p.getDescripcion());
            ps.setString(5, p.getObservaciones());
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error en agregar: " + e.getMessage());
        }
    }

    public void eliminar(String codigo) {
        String sql = "DELETE FROM PRODUCTO WHERE COD_PRODUCTO=?";
        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1, codigo);
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error en eliminar: " + e.getMessage());
        }
    }

    public void actualizar(Producto p) {
        String sql = "UPDATE PRODUCTO SET NOMBRE=?, PRECIO=?, DESCRIPCION=?, OBSERVACIONES=? WHERE COD_PRODUCTO=?";
        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1, p.getNombre());
            ps.setDouble(2, p.getPrecio());
            ps.setString(3, p.getDescripcion());
            ps.setString(4, p.getObservaciones());
            ps.setString(5, p.getCodigo());
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error en actualizar: " + e.getMessage());
        }
    }

    public Producto buscar(String codigo) {
        Producto p = null;
        String sql = "SELECT * FROM PRODUCTO WHERE COD_PRODUCTO=?";
        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1, codigo);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                p = new Producto();
                p.setCodigo(rs.getString("COD_PRODUCTO"));
                p.setNombre(rs.getString("NOMBRE"));
                p.setPrecio(rs.getDouble("PRECIO"));
                p.setDescripcion(rs.getString("DESCRIPCION"));
                p.setObservaciones(rs.getString("OBSERVACIONES"));
            }
        } catch (Exception e) {
            System.out.println("Error en buscar: " + e.getMessage());
        }
        return p;
    }

    public ArrayList<Producto> listar() {
        ArrayList<Producto> lista = new ArrayList<>();
        String sql = "SELECT * FROM PRODUCTO";
        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Producto p = new Producto();
                p.setCodigo(rs.getString("COD_PRODUCTO"));
                p.setNombre(rs.getString("NOMBRE"));
                p.setPrecio(rs.getDouble("PRECIO"));
                p.setDescripcion(rs.getString("DESCRIPCION"));
                p.setObservaciones(rs.getString("OBSERVACIONES"));
                lista.add(p);
            }
        } catch (Exception e) {
            System.out.println("Error en listar: " + e.getMessage());
        }
        return lista;
    }
}