
package model.estacionamiento;

/**
 *
 * @author JacobPG
 */
public class Espacio {
    private Integer identificacion;
    private TEspacio tipo;
    private String rotulacion;

    public Espacio(Integer identificacion, TEspacio tipo, String rotulacion) {
        this.identificacion = identificacion;
        this.tipo = tipo;
        this.rotulacion = rotulacion;
    }
    
    
    
    public Integer getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(Integer identificacion) {
        this.identificacion = identificacion;
    }

    public TEspacio getTipo() {
        return tipo;
    }

    public void setTipo(TEspacio tipo) {
        this.tipo = tipo;
    }

    public String getRotulacion() {
        return rotulacion;
    }

    public void setRotulacion(String rotulacion) {
        this.rotulacion = rotulacion;
    }
    
    

}
