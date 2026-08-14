
package MODELO;


public class Categoria {
    private String Codigo;
    private String Nombre;
    private String descp;
    private String Obs;

    public Categoria() {
    }
    
    public Categoria(String Codigo, String Nombre, String descp,String Obs){
        this.Codigo=Codigo;
        this.Nombre=Nombre;
        this.descp=descp;
        this.Obs=Obs;
    }

    public String getCodigo() {
        return Codigo;
    }

    public void setCodigo(String Codigo) {
        this.Codigo = Codigo;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public String getDescp() {
        return descp;
    }

    public void setDescp(String descp) {
        this.descp = descp;
    }

    public String getObs() {
        return Obs;
    }

    public void setObs(String Obs) {
        this.Obs = Obs;
    }
    
    
    
}
