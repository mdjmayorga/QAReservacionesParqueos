package controller.dao;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import model.estacionamiento.Contacto;
import model.estacionamiento.Estacionamiento;
import model.estacionamiento.EstacionamientoContratado;

public class DAOContactoImpl implements DAOTrasaccional {

    private static DAOContactoImpl accesoContacto;

    Conexion conector = null;

    
    public DAOContactoImpl() {
    }
    
    public static DAOContactoImpl getInstance(){
        if (accesoContacto == null)
            accesoContacto = new DAOContactoImpl();
        return accesoContacto;
    }

    @Override
    public boolean create(Object obj) throws SQLException {
        EstacionamientoContratado estacionamiento = (EstacionamientoContratado)obj;
        ArrayList<Contacto> contactos = estacionamiento.getContactos();
        for(int i = 0;i < contactos.size();i++){
            try {
                conector.crearContacto(contactos.get(i).getnombre(), contactos.get(i).gettelefono(), estacionamiento.getId());
            } catch (SQLException ex) {
                Logger.getLogger(DAOFuncionarioImpl.class.getName()).log(Level.SEVERE, null, ex);
                return false;
            }
        }
        return true;
    }

    @Override
    public Object get(Object key) throws SQLException {
        int idEstacionamiento = (int) key;
        try {
            return conector.getContactos(idEstacionamiento);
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
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public boolean delete(Object obj) {
        Estacionamiento estacionamiento = (Estacionamiento) obj;
        int idEstacionamiento = estacionamiento.getId();
        try {
            return conector.borrarContactos(idEstacionamiento);
        } catch (SQLException ex) {
            Logger.getLogger(DAOFuncionarioImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }
    
}
