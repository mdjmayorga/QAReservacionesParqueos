package controller.dao;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import model.Dia;
import model.estacionamiento.Estacionamiento;
import model.estacionamiento.HorarioEstacionamiento;

public class DAOHorarioEstImpl implements DAOTrasaccional{

    // instancia autorreferenciada para el uso de Singleton
    private static DAOHorarioEstImpl accesoHorario;
    
    //Acceso controlado
    private List<HorarioEstacionamiento> listaHorario = new ArrayList<HorarioEstacionamiento>();

    Conexion conector = Conexion.getInstance();

    public DAOHorarioEstImpl() {
    }
    
    public static DAOHorarioEstImpl getInstance(){
        if (accesoHorario == null)
            accesoHorario = new DAOHorarioEstImpl();
        return accesoHorario;
    }

    @Override
    public boolean create(Object obj) {
        Estacionamiento estacionamiento = (Estacionamiento)obj;
        int idEstacionamiento = estacionamiento.getId();
        ArrayList <HorarioEstacionamiento> horario = estacionamiento.getHorario();
        for(int i = 0;i < horario.size();i++){
            try {
                conector.asociaHorario(idEstacionamiento, horario.get(i).getDia(), horario.get(i).getHoraEntrada(), horario.get(i).getHoraSalida());
            } catch (SQLException ex) {
                Logger.getLogger(DAOFuncionarioImpl.class.getName()).log(Level.SEVERE, null, ex);
                return false;
            }
        }
        return true;
    }

    @Override
    public Object get(Object key) {
        int idEstacionamiento = (int) key;
        try {
            return conector.getHorarioEstacionamiento(idEstacionamiento);
        } catch (SQLException ex) {
            Logger.getLogger(DAOFuncionarioImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

    @Override
    public List getAll() {
        return listaHorario;
    }

    @Override
    public boolean update(Object obj) {
        HorarioEstacionamiento nuevoHorario = (HorarioEstacionamiento)obj;
        for(int i = 0;i < listaHorario.size();i++){
            HorarioEstacionamiento HorarioActual = listaHorario.get(i);
            if (HorarioActual.equals(nuevoHorario)){
                listaHorario.set(i,nuevoHorario);
                return true;
            }     
        }
        return false;
    }
    
    @Override
    public boolean delete(Object obj) {
        Estacionamiento estacionamiento = (Estacionamiento) obj;
        int idEstacionamiento = estacionamiento.getId();
        try {
            return conector.borrarHorarioEstacionamiento(idEstacionamiento);
        } catch (SQLException ex) {
            Logger.getLogger(DAOFuncionarioImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }
    
}
