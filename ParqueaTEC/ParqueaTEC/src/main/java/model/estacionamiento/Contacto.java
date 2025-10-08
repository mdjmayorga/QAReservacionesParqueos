package model.estacionamiento;

public class Contacto {

    private String nombre;
    private int telefono;
    
    public Contacto(String nombre,int telefono){
        this.nombre = nombre;
        this.telefono = telefono;
    }

    public String getnombre(){
        return nombre;
    }

    public void setnombre(String nombre){
        this.nombre = nombre;
    }

    public int gettelefono(){
        return telefono;
    }

    public void settelefono(int telefono){
        this.telefono = telefono;
    }
}
