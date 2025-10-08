
package controller.dao;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import model.estacionamiento.Estacionamiento;
import model.estacionamiento.EstacionamientoPropio;

/**
 *
 * @author JacobPG
 */
public class DAOEstacionamientoImpl implements DAOTrasaccional{
    
    // instancia autorreferenciada para el uso de Singleton
    private static DAOEstacionamientoImpl accesoEstacionamiento;
    
    //Acceso controlado
    private List<Estacionamiento> listaEstacionamiento = new ArrayList<Estacionamiento>();
    
    Conexion conector = null;

    
    public DAOEstacionamientoImpl() {
    }
    
    public static DAOEstacionamientoImpl getInstance(){
        if (accesoEstacionamiento == null)
            accesoEstacionamiento = new DAOEstacionamientoImpl();
        return accesoEstacionamiento;
    }
    

    @Override
    public boolean create(Object obj) {
        EstacionamientoPropio nuevoEstacionamiento = (EstacionamientoPropio)obj;
        try {
            if (conector.isEstacionamiento(nuevoEstacionamiento.getId()) == null)
                return false;
            conector.insertarEstacionamiento(nuevoEstacionamiento.getNombre(), nuevoEstacionamiento.getUbicacion(), nuevoEstacionamiento.getActivo(), nuevoEstacionamiento.getArchivoImagen());
        } catch (SQLException ex) {
            Logger.getLogger(DAOFuncionarioImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
        return true;
    }

    @Override
    public Object get(Object key) {
        int idEstacionamiento = (int) key;
        try {
            return conector.getEstacionamiento(idEstacionamiento);
        } catch (SQLException ex) {
            Logger.getLogger(DAOFuncionarioImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

    @Override
    public List getAll() {
        try {
            return conector.getAllEstacionamientos();
        } catch (SQLException ex) {
            Logger.getLogger(DAOFuncionarioImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

    @Override
    public boolean update(Object obj) {
        Estacionamiento nuevoEstacionamiento = (Estacionamiento)obj;
        try {
            if (conector.isEstacionamiento(nuevoEstacionamiento.getId()) == null)
                conector.updateEstacionamiento(nuevoEstacionamiento.getId(), nuevoEstacionamiento.getNombre(), nuevoEstacionamiento.getUbicacion(), nuevoEstacionamiento.getActivo(), nuevoEstacionamiento.getArchivoImagen());
                return true;
            } catch (SQLException ex) {
            Logger.getLogger(DAOFuncionarioImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }
    
    @Override
    public boolean delete(Object key) {
        int idEstacionamiento = (int) key;
        try {
            if (conector.isEstacionamiento(idEstacionamiento) == null)
                return conector.borrarEstacionamiento(idEstacionamiento);
        } catch (SQLException ex) {
            Logger.getLogger(DAOFuncionarioImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }

    public List <Estacionamiento> getInformeEstacionamientos(){
        try{
            return conector.getInformEstacionamientos();
        }catch (SQLException ex) {
            Logger.getLogger(DAOFuncionarioImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

}
