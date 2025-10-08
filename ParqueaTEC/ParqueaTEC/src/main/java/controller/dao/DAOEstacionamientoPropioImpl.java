package controller.dao;

import java.sql.SQLException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import model.estacionamiento.EstacionamientoPropio;

public class DAOEstacionamientoPropioImpl implements DAOTrasaccional {

    private static DAOEstacionamientoPropioImpl accesoEstacionamiento;

    Conexion conector = null;

    
    public DAOEstacionamientoPropioImpl() {
    }
    
    public static DAOEstacionamientoPropioImpl getInstance(){
        if (accesoEstacionamiento == null)
            accesoEstacionamiento = new DAOEstacionamientoPropioImpl();
        return accesoEstacionamiento;
    }

    @Override
    public boolean create(Object obj) throws SQLException {
        EstacionamientoPropio nuevoEstacionamiento = (EstacionamientoPropio)obj;
        try {
            if (conector.isEstacionamiento(nuevoEstacionamiento.getId())!=null)
                return false;
            conector.insertarEstacionamiento(nuevoEstacionamiento.getNombre(), nuevoEstacionamiento.getUbicacion(), nuevoEstacionamiento.getActivo(), nuevoEstacionamiento.getArchivoImagen());
            conector.crearEstacionamientoPropio(nuevoEstacionamiento.getImagen_distribucion(), nuevoEstacionamiento.getId());;
        } catch (SQLException ex) {
            Logger.getLogger(DAOFuncionarioImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
        return true;
    }

    @Override
    public Object get(Object key) throws SQLException {
        int idEstacionamiento = (int) key;
        try {
            return conector.getEstacionamientoPropio(idEstacionamiento);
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
        EstacionamientoPropio nuevoEstacionamiento = (EstacionamientoPropio)obj;
        try {
            if (conector.isEstacionamiento(nuevoEstacionamiento.getId())!=null)
                return false;
            conector.updateEstacionamiento(nuevoEstacionamiento.getId(), nuevoEstacionamiento.getNombre(), nuevoEstacionamiento.getUbicacion(), 
                                            nuevoEstacionamiento.getActivo(), nuevoEstacionamiento.getArchivoImagen());
            
            conector.updateEstacionamientoPropio(nuevoEstacionamiento.getImagen_distribucion(), nuevoEstacionamiento.getId());;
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
