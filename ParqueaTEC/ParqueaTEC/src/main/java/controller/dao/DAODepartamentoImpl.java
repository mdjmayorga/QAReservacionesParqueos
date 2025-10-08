package controller.dao;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import model.funcionario.Departamento;

public class DAODepartamentoImpl implements DAOTrasaccional{

    // instancia autorreferenciada para el uso de Singleton
    private static DAODepartamentoImpl accesoDepartamento;
    
    //Acceso controlado
    private List<Departamento> listaDepartamento = new ArrayList<Departamento>();

    Conexion conector = Conexion.getInstance();
    public DAODepartamentoImpl() {
    }
    
    public static DAODepartamentoImpl getInstance(){
        if (accesoDepartamento == null)
            accesoDepartamento = new DAODepartamentoImpl();
        return accesoDepartamento;
    }

    @Override
    public boolean create(Object obj) {
        Departamento nuevoDepartamento = (Departamento)obj;
        for(int i = 0;i < listaDepartamento.size();i++){
            Departamento departamentoActual = listaDepartamento.get(i);
            if (departamentoActual.equals(nuevoDepartamento))
                return false;
        }
        return listaDepartamento.add(nuevoDepartamento);
    }

    @Override
    public Object get(Object key) {
        String codigoDepartamento = (String) key;
        try {
            
            return conector.getDepartamento(codigoDepartamento);
        } catch (SQLException ex) {
            Logger.getLogger(DAOFuncionarioImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

    @Override
    public List getAll() {
        return listaDepartamento;
    }

    @Override
    public boolean update(Object obj) {
        Departamento nuevoDepartamento = (Departamento)obj;
        for(int i = 0;i < listaDepartamento.size();i++){
            Departamento departamentoActual = listaDepartamento.get(i);
            if (departamentoActual.equals(nuevoDepartamento)){
                listaDepartamento.set(i,nuevoDepartamento);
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