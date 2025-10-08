package controller.dao;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import model.estacionamiento.Espacio;
import model.estacionamiento.Estacionamiento;

public class DAOEspacioImpl implements DAOTrasaccional{
    // instancia autorreferenciada para el uso de Singleton
    private static DAOEspacioImpl accesoEspacio;
    
    //Acceso controlado
    private List<Espacio> listaEspacio = new ArrayList<Espacio>();

    Conexion conector = Conexion.getInstance();

    public DAOEspacioImpl() {
    }
    
    public static DAOEspacioImpl getInstance(){
        if (accesoEspacio == null)
            accesoEspacio = new DAOEspacioImpl();
        return accesoEspacio;
    }

    @Override
    public boolean create(Object obj) {
        Estacionamiento estacionamiento = (Estacionamiento)obj;
        int idEstacionamiento = estacionamiento.getId();
        ArrayList <Espacio> espacio = estacionamiento.getListaEspacios();
        for(int i = 0;i < espacio.size();i++){
            try {
                conector.crearEspacio(idEstacionamiento, espacio.get(i).getIdentificacion(), espacio.get(i).getTipo(), espacio.get(i).getRotulacion());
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
            return conector.getEspacio(idEstacionamiento);
        } catch (SQLException ex) {
            Logger.getLogger(DAOFuncionarioImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

    @Override
    public List getAll() {
        return listaEspacio;
    }

    @Override
    public boolean update(Object obj) {
        Espacio nuevoEspacio = (Espacio)obj;
        for(int i = 0;i < listaEspacio.size();i++){
            Espacio espacioActual = listaEspacio.get(i);
            if (espacioActual.equals(nuevoEspacio)){
                listaEspacio.set(i,nuevoEspacio);
                return true;
            }     
        }
        return false;
    }
    
    @Override
    public boolean delete(Object obj) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}
