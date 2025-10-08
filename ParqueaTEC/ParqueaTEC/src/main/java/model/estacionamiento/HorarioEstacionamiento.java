
package model.estacionamiento;

import java.sql.Time;
import model.Dia;

/**
 *
 * @author JacobPG
 */
public class HorarioEstacionamiento {
    private Time horaEntrada;
    private Time horaSalida;
    private Dia dia;

    public HorarioEstacionamiento(Time horaEntrada, Time horaSalida, Dia dia) {
        this.horaEntrada = horaEntrada;
        this.horaSalida = horaSalida;
        this.dia = dia;
    }

    public Time getHoraEntrada() {
        return horaEntrada;
    }

    public void setHoraEntrada(Time horaEntrada) {
        this.horaEntrada = horaEntrada;
    }

    public Time getHoraSalida() {
        return horaSalida;
    }

    public void setHoraSalida(Time horaSalida) {
        this.horaSalida = horaSalida;
    }

    public Dia getDia() {
        return dia;
    }

    public void setDia(Dia dia) {
        this.dia = dia;
    }
    
    
    

}
