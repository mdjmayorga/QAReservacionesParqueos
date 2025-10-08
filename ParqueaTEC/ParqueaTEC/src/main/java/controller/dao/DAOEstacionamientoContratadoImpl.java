package controller.dao;

import java.sql.SQLException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import model.estacionamiento.EstacionamientoContratado;

public class DAOEstacionamientoContratadoImpl implements DAOTrasaccional {

    private static DAOEstacionamientoContratadoImpl accesoEstacionamiento;

    Conexion conector = null;

    
    public DAOEstacionamientoContratadoImpl() {
    }
    
    public static DAOEstacionamientoContratadoImpl getInstance(){
        if (accesoEstacionamiento == null)
            accesoEstacionamiento = new DAOEstacionamientoContratadoImpl();
        return accesoEstacionamiento;
    }

    @Override
    public boolean create(Object obj) throws SQLException {
        EstacionamientoContratado nuevoEstacionamiento = (EstacionamientoContratado)obj;
        try {
            if (conector.isEstacionamiento(nuevoEstacionamiento.getId()) == null)
                return false;
            conector.insertarEstacionamiento(nuevoEstacionamiento.getNombre(), nuevoEstacionamiento.getUbicacion(), nuevoEstacionamiento.getActivo(), nuevoEstacionamiento.getArchivoImagen());
            conector.crearEstacionamientoContratado(nuevoEstacionamiento.getarchivoContrato(), nuevoEstacionamiento.getId());;
        } catch (SQLException ex) {
            Logger.getLogger(DAOFuncionarioImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
        return true;
    }

    @Override
    public Object get(Object key) throws SQLException {
        int idEstacionamiento = (int) key;
        try {
            return conector.getEstacionamientoContratado(idEstacionamiento);
        } catch (SQLException ex) {
            Logger.getLogger(DAOFuncionarioImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

    @Override
    public List getAll() throws SQLException {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public boolean update(Object obj) {
        EstacionamientoContratado nuevoEstacionamiento = (EstacionamientoContratado)obj;
        try {
            if (conector.isEstacionamiento(nuevoEstacionamiento.getId()) == null)
                return false;
            conector.updateEstacionamiento(nuevoEstacionamiento.getId(), nuevoEstacionamiento.getNombre(), nuevoEstacionamiento.getUbicacion(), nuevoEstacionamiento.getActivo(), nuevoEstacionamiento.getArchivoImagen());
            conector.updateEstacionamientoContratado(nuevoEstacionamiento.getarchivoContrato(), nuevoEstacionamiento.getId());;
        } catch (SQLException ex) {
            Logger.getLogger(DAOFuncionarioImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
        return true;
    }

    @Override
    public boolean delete(Object obj) {
        // TODO Auto-generated method stub
        return false;
    }
    
}
