package controller.dao;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Dia;
import model.funcionario.Funcionario;
import model.funcionario.Horario;
import java.util.logging.Level;
import java.util.logging.Logger;

public class DAOHorarioImpl implements DAOTrasaccional{
    // instancia autorreferenciada para el uso de Singleton
    private static DAOHorarioImpl accesoHorario;
    
    //Acceso controlado
    private List<Horario> listaHorario = new ArrayList<Horario>();

    Conexion conector = Conexion.getInstance();

    public DAOHorarioImpl() {
    }
    
    public static DAOHorarioImpl getInstance(){
        if (accesoHorario == null)
            accesoHorario = new DAOHorarioImpl();
        return accesoHorario;
    }

    @Override
    public boolean create(Object obj) {
        Funcionario funcionario = (Funcionario)obj;
        int cedula = funcionario.getCedula();
        ArrayList <Horario> horario = funcionario.getHorario();
        for(int i = 0;i < horario.size();i++){
            try {
                conector.asociaHorario(cedula, horario.get(i).getDia(), horario.get(i).getHoraEntrada(), horario.get(i).getHoraSalida());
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
        return listaHorario;
    }

    @Override
    public boolean update(Object obj) {
        Funcionario funcionario = (Funcionario)obj;
        int cedula = funcionario.getCedula();
        
        /**Para la actualización ya que no se actualiza de uno a 1, sino que se puede borrar horarios y agregar muchos nuevos
          *Lo que se realiza es borrar el horario actual y agregar como uno nuevo el que se está indicando
          **/
        try {
            conector.borrarHorario(cedula);
        } catch (SQLException ex) {
            Logger.getLogger(DAOHorarioImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
        ArrayList <Horario> horario = funcionario.getHorario();
        for(int i = 0;i < horario.size();i++){
            try {
                conector.asociaHorario(cedula, horario.get(i).getDia(), horario.get(i).getHoraEntrada(), horario.get(i).getHoraSalida());
            } catch (SQLException ex) {
                Logger.getLogger(DAOFuncionarioImpl.class.getName()).log(Level.SEVERE, null, ex);
                return false;
            }
        }
        return true;
    }
    
    @Override
    public boolean delete(Object obj) {
        Funcionario funcionario = (Funcionario)obj;
        int cedula = funcionario.getCedula();
        try {
            return conector.borrarHorario(cedula);
        } catch (SQLException ex) {
            Logger.getLogger(DAOFuncionarioImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }
}
