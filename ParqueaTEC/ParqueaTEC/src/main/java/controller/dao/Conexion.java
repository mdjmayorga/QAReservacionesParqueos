
package controller.dao;

import java.sql.Array;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Time;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.eclipse.jetty.server.UserIdentity;

import model.Dia;
import model.TRol;
import model.Usuario;
import model.estacionamiento.Contacto;
import model.estacionamiento.Espacio;
import model.estacionamiento.Estacionamiento;
import model.estacionamiento.EstacionamientoContratado;
import model.estacionamiento.EstacionamientoPropio;
import model.estacionamiento.TEspacio;
import model.funcionario.Departamento;
import model.funcionario.FranjaHoraria;
import model.funcionario.Funcionario;
import model.funcionario.Horario;
import model.funcionario.TFuncionario;


/**
 *
 * @author JacobPG
 */
public class Conexion {
    
    public static Conexion instance;  
    private static Connection con = null;
    private static String sURL = "jdbc:mariadb://parqueatec.club:4140/DB_PARQUEATEC";
    private static String sUSER = "userparqueatec";
    private static String sPASSWORD = "TECdigitalF3";//Se debe cambiar por la contraseña de cada uno

    public static Conexion getInstance() {
        if (instance == null){
            instance = new Conexion();
        }
        return instance;
    }

    private Conexion(){
        conectarDB();
    }
    private static void conectarDB (){
        try {
            
            con = DriverManager.getConnection(sURL,sUSER,sPASSWORD);

        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }
    
    public static void desconectarDB(){
        if(con != null){
            try {
                con.close();
            }
            catch (SQLException e){
                System.err.println("Algo sucedio mal mientras se cierra la conexión");
            }
        }
    }
    
    //          Funcionario

    public void insertarFuncionario(int cedula,String nombre, String apellido1, String apellido2, int telefono, String correoAlterno, String correoInstitucional, Boolean discapacidad, int idTipo,String codigoDepartamento, Boolean activo) throws SQLException{
        String query = "CALL INSERTAR_FUNCIONARIO(?,?,?,?,?,?,?,?,?,?,?)";
        CallableStatement stmt = con.prepareCall(query);
        stmt.setInt("IN_cedula", cedula);
        stmt.setString("IN_nombre", nombre);
        stmt.setString("IN_apellido1", apellido1);
        stmt.setString("IN_apeliido2", apellido2);
        stmt.setInt("IN_telefono", telefono);
        stmt.setString("IN_correoAlterno", correoAlterno);
        stmt.setString("IN_correoInstitucional", correoInstitucional);
        if (discapacidad = true)
            stmt.setInt("IN_discapacidad", 1);
        else
            stmt.setInt("IN_discapacidad", 0);
        stmt.setInt("IN_idTipoFuncionario", idTipo);
        stmt.setString("IN_codDepartamento", codigoDepartamento);
        if (activo = true)
            stmt.setInt("IN_activo", 1);
        else
            stmt.setInt("IN_activo", 0);

        stmt.executeQuery();
        
    }
    
    public List getAllFuncionarios() throws SQLException{
        String query = "SELECT * FROM Funcionario";
        PreparedStatement stmt = con.prepareStatement(query);
        ResultSet rs = stmt.executeQuery();
        List <Funcionario> lista = new ArrayList<Funcionario>();
        while (rs.next()){
            if (rs.getInt("activo") == 1){
                int cedula = rs.getInt("cedula");
                String nombre = rs.getString("nombre");
                String apellido1 = rs.getString("apellido1");
                String apellido2 = rs.getString("apellido2");
                int telefono = rs.getInt("telefono");
                String correoAlterno = rs.getString("correoAlterno");
                String correoInstitucional = rs.getString("correoInstitucional");
                Boolean discapacidad;
                if (rs.getInt("discapacidad") == 1)
                    discapacidad = true;
                else
                    discapacidad = false;
                TFuncionario tipo = TFuncionario.values()[rs.getInt("idTipoFuncionario")];
                int idDepartamento = rs.getInt("idDepartamento");

                Funcionario funcionario = new Funcionario(cedula, nombre, apellido1, apellido2, discapacidad, telefono, correoInstitucional, correoAlterno, true, tipo,null);
                lista.add(funcionario);
            }
        }
        return lista;
    }

    public Funcionario getFuncionario(int cedula) throws SQLException{
        String query = "CALL MOSTRAR_FUNCIONARIO(?)";
        CallableStatement stmt = con.prepareCall(query);
        stmt.setInt("IN_cedula", cedula);
        ResultSet rs = stmt.executeQuery();
        while (rs.next()){
            
            String nombre = rs.getString("nombre");
            String apellido1 = rs.getString("apellido1");
            String apellido2 = rs.getString("apeliido2");
            int telefono = rs.getInt("telefono");
            String correoAlterno = rs.getString("correoAlterno");
            String correoInstitucional = rs.getString("correoInstitucional");
            Boolean discapacidad;
            if (rs.getInt("discapacidad") == 1)
                discapacidad = true;
            else
                discapacidad = false;
            TFuncionario tipo = TFuncionario.valueOf(rs.getString("tipoFuncionario"));
            String codigoDepartamento = rs.getString("codigoDepartamento");
            Departamento departamento = getDepartamento(codigoDepartamento);
            Funcionario funcionario = new Funcionario(cedula, nombre, apellido1, apellido2, discapacidad, telefono, correoInstitucional, correoAlterno, true, tipo,departamento);
            return funcionario;

        }
        return null;  
        
    }

    public void updateFuncionario(int cedula,String nombre, String apellido1, String apellido2, int telefono, String correoAlterno, String correoInstitucional, Boolean discapacidad, int idTipo,String codigoDepartamento, Boolean activo) throws SQLException{
        
        String query = "CALL UPDATE_FUNCIONARIO(?,?,?,?,?,?,?,?,?,?,?)";
        CallableStatement stmt = con.prepareCall(query);
        stmt.setInt("IN_cedula", cedula);
        stmt.setString("IN_nombre", nombre);
        stmt.setString("IN_apellido1", apellido1);
        stmt.setString("IN_apeliido2", apellido2);
        stmt.setInt("IN_telefono", telefono);
        stmt.setString("IN_correoAlterno", correoAlterno);
        stmt.setString("IN_correoInstitucional", correoInstitucional);
        if (discapacidad = true)
            stmt.setInt("IN_discapacidad", 1);
        else
            stmt.setInt("IN_discapacidad", 0);
        stmt.setInt("IN_idTipoFuncionario", idTipo);
        stmt.setString("IN_codDepartamento", codigoDepartamento);
        if (activo = true)
            stmt.setInt("IN_activo", 1);
        else
            stmt.setInt("IN_activo", 0);

        stmt.executeQuery();  
    }
    
    public Boolean deleteFuncionario(int cedula) throws SQLException{
        String query = "CALL BORRAR_FUNCIONARIO(?)";
        CallableStatement stmt = con.prepareCall(query);
        stmt.setInt("IN_cedula", cedula);
        
        return stmt.execute();
        
    }

    public Funcionario isFuncionario(int cedula) throws SQLException{
        Funcionario funcionario = getFuncionario(cedula);
        return funcionario;
    }
    
    //          Estacionamiento
    
    public void insertarEstacionamiento(String nombre, String ubicacion, Boolean activo, String archivoImagen) throws SQLException{
        
        String query = "CALL INSERTAR_ESTACIONAMIENTO(?,?,?,?)";
        CallableStatement stmt = con.prepareCall(query);
        stmt.setString("IN_nombre", nombre);
        stmt.setString("IN_ubicacion", ubicacion);
        stmt.setString("IN_imagen", archivoImagen);
        
        if (activo == true)
            stmt.setInt("IN_activo", 1);
        else
            stmt.setInt("IN_activo", 0);

        stmt.executeQuery();
        
    }
    
    public void updateEstacionamiento(Integer id, String nombre, String ubicacion, Boolean activo, String archivoImagen) throws SQLException{
        
        String query = "CALL UPDATE_ESTACIONAMIENTO(?,?,?,?)";
        CallableStatement stmt = con.prepareCall(query);
        stmt.setInt("IN_idEstacionamiento", id);
        stmt.setString("IN_nombre", nombre);
        stmt.setString("IN_ubicacion", ubicacion);
        stmt.setString("IN_imagen", archivoImagen);
        
        if (activo == true)
            stmt.setInt("IN_activo", 1);
        else
            stmt.setInt("IN_activo", 0);

        stmt.executeQuery();  
    }
    
    public Boolean borrarEstacionamiento(Integer id) throws SQLException{
        
        String query = "CALL BORRAR_ESTACIONAMIENTO(?)";
        CallableStatement stmt = con.prepareCall(query);
        stmt.setInt("IN_idEstacionamiento", id);

        return stmt.execute();
        
    }
    
    public List getAllEstacionamientos() throws SQLException{
        String query = "SELECT * FROM Estacionamiento";
        PreparedStatement stmt = con.prepareStatement(query);
        ResultSet rs = stmt.executeQuery();
        List <Estacionamiento> lista = new ArrayList<Estacionamiento>();
        while (rs.next()){
            if (rs.getInt("activo") == 1){
                Integer id = rs.getInt("idEstacionamiento");
                String nombre = rs.getString("nombre");
                String ubicacion = rs.getString("ubicacion");
                String imagen = rs.getString("imagen");
                Estacionamiento estacionamiento = new Estacionamiento(id, nombre, ubicacion, true, imagen);

                lista.add(estacionamiento);
            }
        }
        return lista;
    }

    public Estacionamiento getEstacionamiento(Integer id) throws SQLException{
        
        String query = "CALL MOSTRAR_ESTACIONAMIENTO(?)";
        CallableStatement stmt = con.prepareCall(query);
        stmt.setInt("IN_idEstacionamiento", id);
        ResultSet rs = stmt.executeQuery();
        while (rs.next()){
            if (rs.getInt("activo") == 1){
                String nombre = rs.getString("nombre");
                String ubicacion = rs.getString("ubicacion");
                String imagen = rs.getString("imagen");
                Estacionamiento estacionamiento = new Estacionamiento(id, nombre, ubicacion, true, imagen);
                return estacionamiento;
            }
        }
        return null; 
    }

    public Estacionamiento isEstacionamiento(Integer id) throws SQLException{
        Estacionamiento estacionamiento = getEstacionamiento(id);
        return estacionamiento;
    }
    
    //          User
    
    public void insertarUsuario(Integer cedula, String username, String password, Integer idRol, Boolean notificarAlterno) throws SQLException{
        
        String query = "CALL INSERTAR_USUARIO(?,?,?,?,?)";
        CallableStatement stmt = con.prepareCall(query);
        stmt.setInt("IN_cedula", cedula);
        stmt.setInt("IN_idRol", idRol);
        stmt.setString("IN_username", username);
        stmt.setString("IN_password", password);
        
        if (notificarAlterno == true)
            stmt.setInt("IN_notificarAlterno", 1);
        else
            stmt.setInt("IN_notificarAlterno", 0);

        stmt.executeQuery();
        
    }
    
    public void updateUsuario(Integer cedula, String username, String password, Integer idRol, Boolean notificarAlterno) throws SQLException{
        
        String query = "CALL UPDATE_USUARIO(?,?,?,?,?)";
        CallableStatement stmt = con.prepareCall(query);
        stmt.setInt("IN_cedula", cedula);
        stmt.setInt("IN_idRol", idRol);
        stmt.setString("IN_username", username);
        stmt.setString("IN_password", password);
        
        if (notificarAlterno == true)
            stmt.setInt("IN_notificarAlterno", 1);
        else
            stmt.setInt("IN_notificarAlterno", 0);

        stmt.executeQuery();
        
    }
    
    public Boolean deleteUsuario(Integer cedula) throws SQLException{
        
        String query = "CALL BORRAR_USUARIO(?)";
        CallableStatement stmt = con.prepareCall(query);
        stmt.setInt("IN_cedula", cedula);

        return stmt.execute();
        
    }
    
    public Usuario getUsuario(Integer cedula) throws SQLException{
        
        String query = "CALL MOSTRAR_USUARIO(?)";
        CallableStatement stmt = con.prepareCall(query);
        stmt.setInt("IN_cedula", cedula);
        ResultSet rs = stmt.executeQuery();
        
        while (rs.next()){
            
            String username = rs.getString("username");
            String password = rs.getString("password");
            
            Boolean notificarAlterno;
            if (rs.getInt("notificarAlterno") == 1)
                notificarAlterno = true;
            else
                notificarAlterno = false;
            
            TRol tipo = TRol.valueOf(rs.getString("nombre"));
            
            Usuario usuario = new Usuario(username, password, tipo, notificarAlterno);
            
            
            return usuario;
            
        }
        return null;  
        
    }
    
    public Usuario isUsuario(int cedula) throws SQLException{
        Usuario user  = getUsuario(cedula);
        return user;
    }
    
    public List getAllUsuarios() throws SQLException{
        
        String query = "CALL MOSTRAR_TODOS_USUARIOS()";
        PreparedStatement stmt = con.prepareStatement(query);
        ResultSet rs = stmt.executeQuery();
        List <Usuario> lista = new ArrayList<Usuario>();
        while (rs.next()){
            
            String username = rs.getString("username");
            String password = rs.getString("password");
            
            Boolean notificarAlterno;
            if (rs.getInt("notificarAlterno") == 1)
                notificarAlterno = true;
            else
                notificarAlterno = false;
            
            TRol tipo = TRol.valueOf(rs.getString("nombre"));
            
            Usuario usuario = new Usuario(username, password, tipo, notificarAlterno);
            
            lista.add(usuario);
            
        }
        return lista;
    }

    public boolean activarMedioAlterno(int cedulaUsuario) throws SQLException{
        String query = "CALL ACTIVAR_ALTERNO(?)";
        CallableStatement stmt = con.prepareCall(query);
        stmt.setInt("IN_cedula", cedulaUsuario);
        return stmt.execute();
    }
    
    public boolean login(String username, String password) throws SQLException{
        String query = "CALL LOGIN(?,?)";
        CallableStatement stmt = con.prepareCall(query);
        stmt.setString("IN_username", username);
        stmt.setString("IN_password", password);
        
        ResultSet rs = stmt.executeQuery();
        
        if(rs.next())
            return true;
        else
            return false;
        
    }
    
    
    
    //Horario
    
    public void asociaHorario(int cedula, Dia dia, Time horaEntrada, Time horaSalida) throws SQLException{
        String query = "CALL INSERTAR_HORARIOFUNCIONARIO(?,?,?,?)";
        CallableStatement stmt = con.prepareCall(query);
        stmt.setInt("IN_cedula",cedula );
        stmt.setTime("IN_horaInicio", horaEntrada);
        stmt.setTime("IN_horaFinal", horaSalida);
        stmt.setString("IN_dia", dia.toString());

        stmt.executeQuery();
    }

    public boolean borrarHorario(int cedula) throws SQLException{
        String query = "CALL BORRAR_HORARIOFUNCIONARIO(?)";
        CallableStatement stmt = con.prepareCall(query);
        stmt.setInt("IN_cedula", cedula);
        return stmt.execute();
    }
    
    //Vehiculo
    
    public void asociaVehiculo(int cedula, String placa) throws SQLException{
        String query = "CALL INSERTAR_VEHICULOFUNCIONARIO(?,?)";
        CallableStatement stmt = con.prepareCall(query);
        stmt.setInt("IN_cedula",cedula );
        stmt.setString("IN_placa", placa);

        stmt.executeQuery();
    }

    public boolean borrarVehiculo(int cedula) throws SQLException{
        String query = "CALL BORRAR_VEHICULOFUNCIONARIO(?)";
        CallableStatement stmt = con.prepareCall(query);
        stmt.setInt("IN_cedula", cedula);
        return stmt.execute();
    }

    //Departamento
    public Departamento getDepartamento(String codigoDepartamento) throws SQLException{
        String query = "CALL MOSTRAR_DEPARTAMENTO(?)";
        CallableStatement stmt = con.prepareCall(query);
        stmt.setString("IN_codigo", codigoDepartamento);
        ResultSet rs = stmt.executeQuery();
        while (rs.next()){
           
            String codigo = rs.getString("codigo");
            String nombre = rs.getString("nombre");
            String descripcion = rs.getString("descripcion");
            Departamento departamento = new Departamento(codigo, nombre, descripcion);
            return departamento;

       }
       return null;
    }

    //HorarioEstacionamiento
    public void asociaHorarioEstacionamiento(int idEstacionamiento, Dia dia, Time horaEntrada, Time horaSalida) throws SQLException{
       String query = "CALL INSERTAR_HORARIOSESTACIONAMIENTO(?,?,?,?)";
       CallableStatement stmt = con.prepareCall(query);
       stmt.setInt("IN_idEstacionamiento",idEstacionamiento );
       stmt.setTime("IN_horaInicio", horaEntrada);
       stmt.setTime("IN_horaFinal", horaSalida);
       stmt.setString("IN_dia", dia.toString());

       stmt.executeQuery();
   }

    public boolean borrarHorarioEstacionamiento(int idEstacionamiento) throws SQLException{
        String query = "CALL BORRAR_HORARIOSESTACIONAMIENTO(?)";
        CallableStatement stmt = con.prepareCall(query);
        stmt.setInt("IN_idEstacionamiento", idEstacionamiento);
        return stmt.execute();
    }

    public ArrayList <Horario> getHorarioEstacionamiento(int id) throws SQLException{
        ArrayList <Horario> listaHorarios = new ArrayList<Horario>();
        String query = "CALL MOSTRAR_HORARIOS_EST(?)";
        CallableStatement stmt = con.prepareCall(query);
        stmt.setInt("IN_idEstacionamiento", id);
        ResultSet rs = stmt.executeQuery();
        while (rs.next()){
            Time horaInicio = rs.getTime("horaInicio");
            Time horaFin = rs.getTime("horaFinal");
            Dia dia = Dia.valueOf(rs.getString("dia"));
            listaHorarios.add(new Horario(horaInicio, horaFin, dia));
        }
        return listaHorarios;
        
    }

    //Espacio
    public void crearEspacio(int idEstacionamiento,int identificacion,TEspacio tipoEspacio, String rotulacion) throws SQLException{
        String query = "CALL INSERTAR_ESPACIOS(?,?,?}";
        CallableStatement stmt = con.prepareCall(query);
        stmt.setInt("IN_idEstacionamiento", idEstacionamiento);
        stmt.setInt("IN_TipoEspacio", tipoEspacio.ordinal());
        stmt.setString("IN_rotulacion", rotulacion);

        stmt.executeQuery();
    }

    public ArrayList <Espacio> getEspacio(int id) throws SQLException{
        ArrayList <Espacio> listaEspacios = new ArrayList<Espacio>();
        String query = "CALL MOSTRAR_ESPACIO(?)";
        CallableStatement stmt = con.prepareCall(query);
        stmt.setInt("IN_idEstacionamiento", id);
        ResultSet rs = stmt.executeQuery();
        while (rs.next()){
            String rotulacion = rs.getString("rotulacion");
            int idEspacio  = rs.getInt("idEspacio");
            TEspacio tipoEspacio = TEspacio.valueOf(rs.getString("tipoespacio"));
            listaEspacios.add(new Espacio(idEspacio, tipoEspacio, rotulacion));
        }
        return listaEspacios;
        
    }
    
    
    
    
    //EstacionamientoPropio
    public void crearEstacionamientoPropio(String imagen,int idEstacionamiento) throws SQLException{
        String query = "CALL INSERTAR_PROPIO(?,?)";
        CallableStatement stmt = con.prepareCall(query);
        stmt.setString("IN_imagen", imagen);
        stmt.setInt("IN_idEstacionamiento", idEstacionamiento);
        stmt.executeQuery();
    }

    public EstacionamientoPropio getEstacionamientoPropio(Integer id) throws SQLException{
        
        String query = "CALL MOSTRAR_PROPIO(?)";
        CallableStatement stmt = con.prepareCall(query);
        stmt.setInt("IN_idEstacionamiento", id);
        ResultSet rs = stmt.executeQuery();
        Estacionamiento estacionamiento = (Estacionamiento) getEstacionamiento(id);
        while (rs.next()){
            String imagen = rs.getString("imagen");
            EstacionamientoPropio estacionamientoPropio = new EstacionamientoPropio(id, estacionamiento.getNombre(), estacionamiento.getUbicacion(), true, estacionamiento.getArchivoImagen(),imagen);
            return estacionamientoPropio;
        }
        return null; 
    }

    public void updateEstacionamientoPropio(String imagen,int idEstacionamiento) throws SQLException{
        String query = "CALL UPDATE_PROPIO(?,?)";
        CallableStatement stmt = con.prepareCall(query);
        stmt.setString("IN_imagen", imagen);
        stmt.setInt("IN_idEstacionamiento", idEstacionamiento);
        stmt.executeQuery();
    }
    
    //EstacionamientoContratado
    public void crearEstacionamientoContratado(String contrato,int idEstacionamiento) throws SQLException{
        String query = "CALL INSERTAR_CONTRATADO(?,?)";
        CallableStatement stmt = con.prepareCall(query);
        stmt.setString("IN_archivoContrato", contrato);
        stmt.setInt("IN_idEstacionamiento", idEstacionamiento);
        stmt.executeQuery();
    }

    public EstacionamientoContratado getEstacionamientoContratado(Integer id) throws SQLException{
        
        String query = "CALL MOSTRAR_CONTRATADO(?)";
        CallableStatement stmt = con.prepareCall(query);
        stmt.setInt("IN_idEstacionamiento", id);
        ResultSet rs = stmt.executeQuery();
        Estacionamiento estacionamiento = (Estacionamiento) getEstacionamiento(id);
        while (rs.next()){
            String contrato = rs.getString("archivoContrato");
            EstacionamientoContratado estacionamientoContratado = new EstacionamientoContratado(id, estacionamiento.getNombre(), estacionamiento.getUbicacion(), true, estacionamiento.getArchivoImagen(),contrato);
            return estacionamientoContratado;
        }
        return null; 
    }

    public void updateEstacionamientoContratado(String contrato,int idEstacionamiento) throws SQLException{
        String query = "CALL UPDATE_CONTRATADO(?,?)";
        CallableStatement stmt = con.prepareCall(query);
        stmt.setString("IN_archivoContrato", contrato);
        stmt.setInt("IN_idEstacionamiento", idEstacionamiento);
        stmt.executeQuery();
    }
    
    //Contacto
    public void crearContacto(String nombre, int telefono, int idEstacionamiento) throws SQLException{
        String query = "CALL INSERTAR_CONTACTO(?,?,?)";
        CallableStatement stmt = con.prepareCall(query);
        stmt.setString("IN_nombre", nombre);
        stmt.setInt("IN_telefono", telefono);
        stmt.setInt("IN_idEstacionamiento", idEstacionamiento);
        stmt.executeQuery();
    }

    public ArrayList <Contacto> getContactos(int id) throws SQLException{
        ArrayList <Contacto> listaContactos = new ArrayList<Contacto>();
        String query = "CALL MOSTRAR_CONTACTOS(?)";
        CallableStatement stmt = con.prepareCall(query);
        stmt.setInt("IN_idEstacionamiento", id);
        ResultSet rs = stmt.executeQuery();
        while (rs.next()){
            String nombre = rs.getString("nombre");
            int telefono  = rs.getInt("telefono");
            listaContactos.add(new Contacto(nombre, telefono));
        }
        return listaContactos;
    }
    
    public Boolean borrarContactos(int id) throws SQLException{
        
        String query = "CALL BORRAR_CONTACTOS(?)";
        CallableStatement stmt = con.prepareCall(query);
        stmt.setInt("IN_idEstacionamiento", id);
      
        
        return stmt.execute();
    }
    
    //Informes

    public List<Funcionario> getInformeFuncionarioOrdenados () throws SQLException{
        String query = "CALL INFORME_FUNCIONARIOS()";
        CallableStatement stmt = con.prepareCall(query);
        ResultSet rs = stmt.executeQuery();
        List <Funcionario> lista = new ArrayList<Funcionario>();
        
        while (rs.next()){
            Integer cedula = rs.getInt("cedula");
            String nombre = rs.getString("nombre");
            String apellido1 = rs.getString("apellido1");
            String apellido2 = rs.getString("apellido2");
            int telefono = rs.getInt("telefono");
            String correoAlterno = rs.getString("correoAlterno");
            String correoInstitucional = rs.getString("correoInstitucional");
            Boolean discapacidad;
            if (rs.getInt("discapacidad") == 1)
                discapacidad = true;
            else
                discapacidad = false;
            TFuncionario tipo = TFuncionario.valueOf(rs.getString("tipoFuncionario"));
            
            String codigoDepartamento = rs.getString("codigoDepartento");
            Departamento departamento = getDepartamento(codigoDepartamento);
            
            Funcionario funcionario = new Funcionario(cedula, nombre, apellido1, apellido2, discapacidad, telefono, correoInstitucional, correoAlterno, true, tipo,departamento);
            
            lista.add(funcionario);
        }
        return lista;  
        
    } 
    
    
    public List<Funcionario> getInformeFuncionarioDepartamento (String codDepartamento) throws SQLException{
        String query = "CALL INFORME_FUNCIONARIOS_DEP(?)";
        CallableStatement stmt = con.prepareCall(query);
        
        stmt.setString("IN_codDepartamento", codDepartamento);
        
        ResultSet rs = stmt.executeQuery();
        List <Funcionario> lista = new ArrayList<Funcionario>();
        
        while (rs.next()){
            Integer cedula = rs.getInt("cedula");
            String nombre = rs.getString("nombre");
            String apellido1 = rs.getString("apellido1");
            String apellido2 = rs.getString("apellido2");
            int telefono = rs.getInt("telefono");
            String correoAlterno = rs.getString("correoAlterno");
            String correoInstitucional = rs.getString("correoInstitucional");
            Boolean discapacidad;
            if (rs.getInt("discapacidad") == 1)
                discapacidad = true;
            else
                discapacidad = false;
            TFuncionario tipo = TFuncionario.valueOf(rs.getString("tipoFuncionario"));
            
            String codigoDepartamento = rs.getString("codigoDepartento");
            Departamento departamento = getDepartamento(codigoDepartamento);
            
            Funcionario funcionario = new Funcionario(cedula, nombre, apellido1, apellido2, discapacidad, telefono, correoInstitucional, correoAlterno, true, tipo,departamento);
            
            lista.add(funcionario);
        }
        return lista;  
        
    } 
    
    public List<Estacionamiento> getInformEstacionamientos() throws SQLException{
        String query = "CALL INFORME_ESTACIONAMIENTOS()";
        CallableStatement stmt = con.prepareCall(query);
        ResultSet rs = stmt.executeQuery();
        List <Estacionamiento> lista = new ArrayList<Estacionamiento>();
        Object estacionamiento;
        while (rs.next()){
            int id = rs.getInt("idEstacionamiento");
            String nombre = rs.getString("nombre");
            String ubicacion = rs.getString("ubicacion");
            boolean activo;
            if (rs.getInt("activo") == 1)
                activo = true;
            else
                activo = false;
            String imagen = rs.getString("imagen");
            if(rs.getString("tipoEstacionamiento") == "Propio"){
                estacionamiento = new EstacionamientoPropio(id, nombre, ubicacion, activo, imagen);
                lista.add((EstacionamientoPropio) estacionamiento);
            }
            else{
                estacionamiento = new EstacionamientoContratado(id, nombre, ubicacion, activo, imagen);
                lista.add((EstacionamientoContratado) estacionamiento);
            }
        }
        return lista;
    }
    
    public List getInformeFranjas () throws SQLException{
        
        String query = "CALL INFORME_FRANJAS()";
        CallableStatement stmt = con.prepareCall(query);
        
        ResultSet rs = stmt.executeQuery();
        List <FranjaHoraria> lista = new ArrayList<FranjaHoraria>();
        
        while (rs.next()){
            Integer cantidad = rs.getInt("cantidad");
            
            Time horaInicio = Time.valueOf(rs.getString("horaInicio"));
            Time horaFinal = Time.valueOf(rs.getString("horaFinal"));
             
            Dia dia = Dia.valueOf(rs.getString("dia"));
            
            FranjaHoraria franja = new FranjaHoraria(cantidad, new Horario(horaInicio, horaFinal, dia) );
            
            lista.add(franja);
        }
        
        lista = FranjaHoraria.definiFranjas((ArrayList<FranjaHoraria>) lista);
        
        return lista;
        
    }
    
    
    
    

}
