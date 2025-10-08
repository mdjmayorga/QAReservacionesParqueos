
package model.funcionario;

import java.sql.Time;
import java.util.ArrayList;
import java.util.List;
import model.Dia;

/**
 *
 * @author JacobPG
 */
public class FranjaHoraria {
    private Integer cantidad;
    private Horario horario;

    public FranjaHoraria(Integer cantidad, Horario horario) {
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
    
    
    
    public static List definiFranjas (ArrayList<FranjaHoraria> Franjas){
        
        ArrayList<FranjaHoraria> nuevasFranjas = new ArrayList<FranjaHoraria>();
        
        Time horaInicial;
        Time horaFinal;
        Dia dia;
        
        //Define la lista de las franjas a Utilizar 
        for (int e = 0; e < 7; e++){
            
            dia = Dia.values()[e];
             
            for(int i = 6; i < 10; i++){
                
                horaInicial = new Time (i,0,0);

                horaFinal = new Time (i+1,0,0);

                nuevasFranjas.add(new FranjaHoraria(0, new Horario(horaInicial, horaFinal, dia) ));
            }
        }
        
        
        for (FranjaHoraria nueva: nuevasFranjas){
            
            for (FranjaHoraria franja: Franjas){
                
                if (nueva.horario.getDia()==franja.horario.getDia()){

                    if((nueva.horario.getHoraEntrada().compareTo(franja.horario.getHoraEntrada())==0 || nueva.horario.getHoraEntrada().compareTo(franja.horario.getHoraEntrada())== 1) &&
                            (nueva.horario.getHoraSalida().compareTo(franja.horario.getHoraSalida())==0 || nueva.horario.getHoraSalida().compareTo(franja.horario.getHoraSalida())== -1)){

                        nueva.setCantidad(nueva.getCantidad()+franja.getCantidad());
                    }
                }
            }           
        }
  
        return nuevasFranjas;
    }
    
    
}
