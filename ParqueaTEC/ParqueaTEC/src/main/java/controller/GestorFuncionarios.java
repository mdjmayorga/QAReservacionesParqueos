
package controller;

import java.sql.SQLException;
import java.util.List;

import controller.dao.DAODepartamentoImpl;
import controller.dao.DAOFuncionarioImpl;
import controller.dao.DAOHorarioImpl;
import controller.dao.DAOVehiculoImpl;
import controller.dao.DAOUserImpl;
import model.funcionario.Funcionario;
import model.Usuario;
import model.funcionario.FranjaHoraria;

/**
 *
 * @author JacobPG
 */
public class GestorFuncionarios {
    public GestorFuncionarios(){
    }
    public boolean agregarFuncionario(Funcionario funcionario) throws SQLException{
        boolean funcionarioCreado = DAOFuncionarioImpl.getInstance().create(funcionario);
        boolean horarioAsociado = DAOHorarioImpl.getInstance().create(funcionario);
        boolean vehiculosAsociados = DAOVehiculoImpl.getInstance().create(funcionario);
        
        boolean usuarioCreado = DAOUserImpl.getInstance().create(funcionario);
        System.out.println(usuarioCreado);
        return funcionarioCreado & horarioAsociado & vehiculosAsociados & usuarioCreado;
        
    }
    public Funcionario getFuncionario (int cedula) throws SQLException{
        
        return (Funcionario) DAOFuncionarioImpl.getInstance().get(cedula);
    }
    public boolean actualizarFuncionario(Funcionario funcionario) throws SQLException{
        boolean funcionarioActualizado = DAOFuncionarioImpl.getInstance().update(funcionario);
        DAOHorarioImpl.getInstance().delete(funcionario);
        boolean horarioActualizado = DAOHorarioImpl.getInstance().create(funcionario);
        DAOVehiculoImpl.getInstance().delete(funcionario);
        boolean vehiculoActualizado = DAOVehiculoImpl.getInstance().create(funcionario);
        
        return funcionarioActualizado & horarioActualizado & vehiculoActualizado;
    }
    public boolean eliminarFuncionario(int cedula) throws SQLException{
        return DAOFuncionarioImpl.getInstance().delete(cedula);
    }
    
    
    public Usuario getUsuario (int cedula) throws SQLException{
        return (Usuario) DAOUserImpl.getInstance().get(cedula);
    }
    
    public boolean actualizarUsuario(Funcionario funcionario) throws SQLException{
        return DAOUserImpl.getInstance().update(funcionario); 
    }
    
    public boolean eliminarUsuario(int cedula) throws SQLException{
        return DAOUserImpl.getInstance().delete(cedula);
    }
    
    public boolean activarMedioAlterno(int cedula) throws SQLException{
        return DAOUserImpl.getInstance().activarMedioAlterno(cedula);
    }
    
    public boolean login(Usuario usuario) throws SQLException{
        return DAOUserImpl.getInstance().login(usuario); 
    }
    
    public List<Funcionario> getInformeFuncionarioOrdenados() throws SQLException{
        return DAOFuncionarioImpl.getInstance().getInformeFuncionarioFuncionarioOrdenados();
    }
    
    public List<Funcionario> getInformeFuncionarioDepartamento(String codDepartamento) throws SQLException{
        return DAOFuncionarioImpl.getInstance().getInformeFuncionarioFuncionarioDepartamento(codDepartamento);
    }
    
    public List<FranjaHoraria> getInformeFranjas() throws SQLException{
        return DAOFuncionarioImpl.getInstance().getInformeFrajas();
    }
    
    
}
