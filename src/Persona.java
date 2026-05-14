
import java.io.Serializable;
import java.time.LocalDate;


public class Persona implements Serializable{

    private String Cedula, Nombre, Usuario, Contraseña, DireccionH,ultimoMovimiento ;
    private Double Saldo;
    private LocalDate FechaH;

    public Persona(String Cedula, String Nombre, String Usuario, String Contraseña, String DireccionH, double Saldo, LocalDate FechaH) {
        this.Cedula = Cedula;
        this.Nombre = Nombre;
        this.Usuario = Usuario;
        this.Contraseña = Contraseña;
        this.DireccionH = DireccionH;
        this.Saldo = Saldo;
        this.FechaH = FechaH;
        this.ultimoMovimiento = ultimoMovimiento;
    }

    public String getUsuario() {
        return Usuario;
    }

    public void setUsuario(String Usuario) {
        this.Usuario = Usuario;
    }

    public String getContraseña() {
        return Contraseña;
    }

    public void setContraseña(String Contraseña) {
        this.Contraseña = Contraseña;
    }

    public String getDireccionH() {
        return DireccionH;
    }

    public void setDireccionH(String DireccionH) {
        this.DireccionH = DireccionH;
    }

    public LocalDate getFechaH() {
        return FechaH;
    }

    public void setFechaH(LocalDate FechaH) {
        this.FechaH = FechaH;
    }
    
    public String getCedula() {
        return Cedula;
    }

    public void setCedula(String Cedula) {
        this.Cedula = Cedula;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public Double getSaldo() {
        return Saldo;
    }

    public void setSaldo(Double Saldo) {
        this.Saldo = Saldo;
    }

    public String getUltimoMovimiento() {
        return ultimoMovimiento;
    }

    public void setUltimoMovimiento(String ultimoMovimiento) {
        this.ultimoMovimiento = ultimoMovimiento;
    }
    

    @Override
    public String toString() {
        return Cedula + "," + Nombre + "," + Usuario + "," + Contraseña + "," + DireccionH + "," + Saldo + "," + FechaH + "," + ultimoMovimiento ;
    }

  
    
}
