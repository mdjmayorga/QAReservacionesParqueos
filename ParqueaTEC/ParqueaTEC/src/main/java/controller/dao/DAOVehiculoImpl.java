package controller.dao;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import model.funcionario.Funcionario;

public class DAOVehiculoImpl implements DAOTrasaccional {
    // instancia autorreferenciada para el uso de Singleton
    private static DAOVehiculoImpl accesoVehiculo;
    

    Conexion conector = Conexion.getInstance();

    public DAOVehiculoImpl() {
    }
    
    public static DAOVehiculoImpl getInstance(){
        if (accesoVehiculo == null)
            accesoVehiculo = new DAOVehiculoImpl();
        return accesoVehiculo;
    }

    @Override
    public boolean create(Object obj) {
        Funcionario funcionario = (Funcionario)obj;
        int cedula = funcionario.getCedula();
        ArrayList <String> vehiculos = funcionario.getVehiculos();
        for(int i = 0;i < vehiculos.size();i++){
            try {
                conector.asociaVehiculo(cedula,vehiculos.get(i));
            } catch (SQLException ex) {
                Logger.getLogger(DAOFuncionarioImpl.class.getName()).log(Level.SEVERE, null, ex);
                return false;
            }
        }
        return true;
    }

    @Override
    public Object get(Object key) {
        return null;
    }

    @Override
    public List getAll() {
        return null;
    }

    @Override
    public boolean update(Object obj) {
        /*Horario nuevoHorario = (Horario)obj;
        for(int i = 0;i < listaHorario.size();i++){
            Horario HorarioActual = listaHorario.get(i);
            if (HorarioActual.equals(nuevoHorario)){
                listaHorario.set(i,nuevoHorario);
                return true;
            }     
        }*/
        return false;
    }
    
    @Override
    public boolean delete(Object obj) {
        Funcionario funcionario = (Funcionario)obj;
        int cedula = funcionario.getCedula();
        try {
            return conector.borrarVehiculo(cedula);
        } catch (SQLException ex) {
            Logger.getLogger(DAOFuncionarioImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }
}
