package ML;

import java.time.LocalDate;

public class Persona {

    private String Nombre;
    private String Apellido;
    private String Correo;
    private LocalDate FechaNacimiento;
    private String Id;
    private char Sexo;

    public Persona() {

    }

    public Persona(String Nombre, String Apellido, String Correo, LocalDate FechaNacimiento, String Id, char Sexo) {
        this.Nombre = Nombre;
        this.Apellido = Apellido;
        this.Correo = Correo;
        this.FechaNacimiento = FechaNacimiento;
        this.Id = Id;
        this.Sexo = Sexo;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public String getApellido() {
        return Apellido;
    }

    public void setApellido(String Apellido) {
        this.Apellido = Apellido;
    }

    public String getCorreo() {
        return Correo;
    }

    public void setCorreo(String Correo) {
        this.Correo = Correo;
    }

    public LocalDate getFechaNacimiento() {
        return FechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate FechaNacimiento) {
        this.FechaNacimiento = FechaNacimiento;
    }

    public String getId() {
        return Id;
    }

    public void setId(String Id) {
        this.Id = Id;
    }

    public char getSexo() {
        return Sexo;
    }

    public void setSexo(char Sexo) {
        this.Sexo = Sexo;
    }
    
    
    // Sobrescribir el método toString() para mostrar los atributos de la persona
    @Override
    public String toString() {
        return "ID: " + Id + ", Nombre: " + Nombre + " " + Apellido + ", Correo: " + Correo + 
               ", Fecha de Nacimiento: " + FechaNacimiento + ", Sexo: " + Sexo;
    }
}
