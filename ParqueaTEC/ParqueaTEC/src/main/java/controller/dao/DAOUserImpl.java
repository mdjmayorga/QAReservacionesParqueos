
package controller.dao;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import model.Usuario;
import model.funcionario.Funcionario;

/**
 *
 * @author JacobPG
 */
public class DAOUserImpl implements DAOTrasaccional{
    
    // instancia autorreferenciada para el uso de Singleton
    private static DAOUserImpl accesoUser;

    //Acceso controlado
    private List<Usuario> listaUser = new ArrayList<Usuario>();
    
    Conexion conector = Conexion.getInstance();

        
    private DAOUserImpl() {
    }
    
    public static DAOUserImpl getInstance(){
        if (accesoUser == null)
            accesoUser = new DAOUserImpl();
        return accesoUser;
    }

    @Override
    public boolean create(Object obj){
        Funcionario nuevoFuncionario = (Funcionario)obj;
        Usuario nuevoUsuario = nuevoFuncionario.getUsuario();
        try {
            if (conector.isUsuario(nuevoFuncionario.getCedula()) != null)
                return false;
            
            conector.insertarUsuario(nuevoFuncionario.getCedula(), nuevoUsuario.getUsername(), nuevoUsuario.getPassword(), 
                                    nuevoUsuario.getRol().ordinal(), nuevoUsuario.getNotificarAlterno());
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(DAOUserImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
        return true;
    }

    @Override
    public Object get(Object key) {
        int cedulaUsuario = (int) key;
        try {
            return conector.getUsuario(cedulaUsuario);
        } catch (SQLException ex) {
            Logger.getLogger(DAOUserImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

    @Override
    public List getAll() {
        try {
            return conector.getAllUsuarios();
        } catch (SQLException ex) {
            Logger.getLogger(DAOUserImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

    @Override
    public boolean update(Object obj) {
        Funcionario nuevoFuncionario = (Funcionario)obj;
        Usuario nuevoUsuario = nuevoFuncionario.getUsuario();
        try {
            if (conector.isUsuario(nuevoFuncionario.getCedula()) != null){
                conector.updateUsuario(nuevoFuncionario.getCedula(), nuevoUsuario.getUsername(), nuevoUsuario.getPassword(), 
                                        nuevoUsuario.getRol().ordinal(), nuevoUsuario.getNotificarAlterno());
                return true;
            }
            } catch (SQLException ex) {
            Logger.getLogger(DAOUserImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }
    
    @Override
    public boolean delete(Object key) {
        int cedulaUsuario = (int) key;
        try {
            if (conector.isUsuario(cedulaUsuario) != null)
                return conector.deleteUsuario(cedulaUsuario);
        } catch (SQLException ex) {
            Logger.getLogger(DAOUserImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }
    
    public boolean activarMedioAlterno(Object key){
        int cedulaUsuario = (int) key;
        
        try {
            if (conector.isUsuario(cedulaUsuario) != null)
                return conector.activarMedioAlterno(cedulaUsuario);
        } catch (SQLException ex) {
            Logger.getLogger(DAOUserImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
 
    }
    
    public boolean login(Object obj){
        Usuario nuevoUsuario = (Usuario)obj;
        
        try {
            return conector.login(nuevoUsuario.getUsername(),nuevoUsuario.getPassword());
        } catch (SQLException ex) {
            Logger.getLogger(DAOUserImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
 
    }

}
