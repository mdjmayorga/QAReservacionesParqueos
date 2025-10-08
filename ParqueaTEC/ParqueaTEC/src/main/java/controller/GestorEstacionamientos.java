
package controller;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import controller.dao.DAOContactoImpl;
import controller.dao.DAOEspacioImpl;
import controller.dao.DAOEstacionamientoContratadoImpl;
import controller.dao.DAOEstacionamientoImpl;
import controller.dao.DAOEstacionamientoPropioImpl;
import controller.dao.DAOHorarioEstImpl;
import model.estacionamiento.Contacto;
import model.estacionamiento.Espacio;
import model.estacionamiento.Estacionamiento;
import model.estacionamiento.EstacionamientoContratado;
import model.estacionamiento.EstacionamientoPropio;
import model.estacionamiento.HorarioEstacionamiento;
import model.funcionario.Horario;

/**
 *
 * @author JacobPG
 */
public class GestorEstacionamientos {
    public GestorEstacionamientos(){
    }
    public boolean agregarEstacionamientoPropio(EstacionamientoPropio estacionamiento) throws SQLException{
        boolean estacionamientoPropioAgregado = DAOEstacionamientoPropioImpl.getInstance().create(estacionamiento);
        boolean horarioAsociado = DAOHorarioEstImpl.getInstance().create(estacionamiento);
        boolean espacioAgregado = DAOEspacioImpl.getInstance().create(estacionamiento);
        return horarioAsociado & espacioAgregado & estacionamientoPropioAgregado;
    }
    public boolean agregarEstacionamientoContratado(EstacionamientoContratado estacionamiento) throws SQLException{
        boolean estacionamientoContratadoAgregado = DAOEstacionamientoContratadoImpl.getInstance().create(estacionamiento);
        boolean contactosAgregados = DAOContactoImpl.getInstance().create(estacionamiento);
        boolean horarioAsociado = DAOHorarioEstImpl.getInstance().create(estacionamiento);
        boolean espacioAgregado = DAOEspacioImpl.getInstance().create(estacionamiento);
        return estacionamientoContratadoAgregado & horarioAsociado & espacioAgregado & contactosAgregados;
    }
    
    
    public boolean actualizarEstacionamientoPropio(EstacionamientoPropio estacionamiento) throws SQLException{
        boolean estacionamientoPropioAgregado = DAOEstacionamientoPropioImpl.getInstance().update(estacionamiento);
        
        DAOHorarioEstImpl.getInstance().delete(estacionamiento);
        boolean horarioAsociado = DAOHorarioEstImpl.getInstance().create(estacionamiento);
        
        //Falta actualiza espacios.
        boolean espacioAgregado = DAOEspacioImpl.getInstance().create(estacionamiento);
        
        return horarioAsociado & espacioAgregado & estacionamientoPropioAgregado;
    }
    public boolean actualizarEstacionamientoContratado(EstacionamientoContratado estacionamiento) throws SQLException{
        boolean estacionamientoContratadoAgregado = DAOEstacionamientoContratadoImpl.getInstance().create(estacionamiento);
        
        DAOContactoImpl.getInstance().delete(estacionamiento);
        boolean contactosAgregados = DAOContactoImpl.getInstance().create(estacionamiento);
        
        DAOHorarioEstImpl.getInstance().delete(estacionamiento);
        boolean horarioAsociado = DAOHorarioEstImpl.getInstance().create(estacionamiento);
        
        //Falta actualiza espacios.
        boolean espacioAgregado = DAOEspacioImpl.getInstance().create(estacionamiento);
        
        return estacionamientoContratadoAgregado & horarioAsociado & espacioAgregado & contactosAgregados;
    }
    
    
    public EstacionamientoPropio getEstacionamientoPropio (int id) throws SQLException{
        EstacionamientoPropio estacionamiento = (EstacionamientoPropio) DAOEstacionamientoPropioImpl.getInstance().get(id);
        ArrayList <HorarioEstacionamiento> horario = (ArrayList <HorarioEstacionamiento>) DAOHorarioEstImpl.getInstance().get(id);
        estacionamiento.setHorario(horario);
        ArrayList <Espacio> listaEspacios = (ArrayList <Espacio>)DAOEspacioImpl.getInstance().get(id);
        estacionamiento.setListaEspacios(listaEspacios);
        return estacionamiento;
    }
    public EstacionamientoContratado getEstacionamientoContratado (int id) throws SQLException{
        EstacionamientoContratado estacionamiento = (EstacionamientoContratado) DAOEstacionamientoContratadoImpl.getInstance().get(id);
        ArrayList <HorarioEstacionamiento> horario = (ArrayList <HorarioEstacionamiento>) DAOHorarioEstImpl.getInstance().get(id);
        estacionamiento.setHorario(horario);
        ArrayList <Espacio> listaEspacios = (ArrayList <Espacio>)DAOEspacioImpl.getInstance().get(id);
        estacionamiento.setListaEspacios(listaEspacios);
        ArrayList <Contacto> listaContactos = (ArrayList <Contacto>)DAOContactoImpl.getInstance().get(id);
        estacionamiento.setListaContactos(listaContactos);
        return estacionamiento;
    }
    public boolean actualizarEstacionamiento(Estacionamiento estacionamiento) throws SQLException{
        boolean estacionamientoActualizado = DAOEstacionamientoImpl.getInstance().update(estacionamiento);
        DAOHorarioEstImpl.getInstance().delete(estacionamiento);
        boolean horarioActualizado = DAOHorarioEstImpl.getInstance().create(estacionamiento);
        return estacionamientoActualizado & horarioActualizado;
    }
    public boolean eliminarEstacionamiento(int id) throws SQLException{
        return DAOEstacionamientoImpl.getInstance().delete(id);
    }

    public List <Estacionamiento> getInformeEstacionamientos() throws SQLException{
        return DAOEstacionamientoImpl.getInstance().getInformeEstacionamientos();
    }
}
