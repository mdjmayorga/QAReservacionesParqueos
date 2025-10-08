
package controller;

import java.util.List;
import model.funcionario.FranjaHoraria;
import model.funcionario.Horario;

/**
 *
 * @author JacobPG
 */
public class DTOFranjaHoraria {
    
    private Integer cantidad;
    private Horario horario;
    
    private List<FranjaHoraria> franjaHorarias;
    

    public DTOFranjaHoraria(Integer cantidad, Horario horario) {
        this.cantidad = cantidad;
        this.horario = horario;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public Horario getHorario() {
        return horario;
    }

    public void setHorario(Horario horario) {
        this.horario = horario;
    }

    public List<FranjaHoraria> getFranjaHorarias() {
        return franjaHorarias;
    }

    public void setFranjaHorarias(List<FranjaHoraria> franjaHorarias) {
        this.franjaHorarias = franjaHorarias;
    }

    
}
