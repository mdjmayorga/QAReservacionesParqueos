package controller;

import static spark.Spark.*;

import static spark.Spark.after;
import static spark.Spark.delete;
import static spark.Spark.get;
import static spark.Spark.notFound;

import java.lang.reflect.Array;
import java.sql.Time;
import java.util.ArrayList;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;

import controller.dao.DAODepartamentoImpl;
import model.Dia;
import model.funcionario.Departamento;
import model.funcionario.Horario;
import model.funcionario.TFuncionario;
import spark.Filter;
import spark.Request;
import spark.Response;

/**
 *
 * @author JacobPG
 */
public class Service {
    
    
    public static void main(String[] args) {
        MainController controller = MainController.getInstance();

        
        port(3030);
        
        //PREVIOS
        Gson gson = new Gson(); 
        /**
            * El tipo de contenido de respuesta para todos las solicitudes sera
            * JSON
        */
        after((req, res) -> {
            res.header("Access-Control-Allow-Origin", "*");
            res.header("Access-Control-Allow-Methods", "GET");
            res.type("application/json");
        });

        /**
        * Mensaje de respuesta para solicitudes que no existan en la API
        */
        notFound((req, res) -> {
            res.status(404);
            return gson.toJson("El recursos que trata de acceder NO EXISTE!!!");
        });
        
        
        get("/funcionario/:cedula", (req, res)-> {
                
                controller.getFuncionario(Integer.valueOf(req.params(":cedula")));
                
                if (controller.getDtoFuncionario().getCedula()>0) {//registro existe
                    res.status(200);
                    return controller.getDtoFuncionario();
                } else {//registro no existe
                    res.status(404); // 404 Not found
                    return "Funcionario no encontrado";
                }
                
        }, gson::toJson);


        post("/insertarfuncionario",(req,res)->{
            if(req.body() != null){
                try{


                    //DTOFuncionario nuevoFuncionario = gson.fromJson(req.body(), DTOFuncionario.class);
                    JsonObject json = new JsonParser().parse(req.body()).getAsJsonObject();
                    /*ArrayList<Horario> nuevoHorarios = new ArrayList<Horario>();
                    JsonArray horarios = json.get("horarios").getAsJsonArray();//[[dia,horai,horaf],[dia,horai,horaf]]
                    
                    for (int i = 0; i < horarios.size(); i++){
                        String dia = horarios.get(i).getAsJsonArray().get(0).getAsString();//[dia,horai,horaf]
                        String horaInicial = horarios.get(i).getAsJsonArray().get(1).getAsString();//[dia,horai,horaf]
                        String horaFinal = horarios.get(i).getAsJsonArray().get(2).getAsString();//[dia,horai,horaf]

                        nuevoHorarios.add(new Horario(Time.valueOf(horaInicial),Time.valueOf(horaFinal),Dia.valueOf(dia)));
                    }

                    ArrayList<String> nuevoVehiculos = new ArrayList<String>();
                    JsonArray vehiculos = json.get("vehiculos").getAsJsonArray();

                    for (int i = 0; i < vehiculos.size(); i++){
                        String vehiculo = vehiculos.get(i).getAsString();

                        nuevoVehiculos.add(vehiculo);
                    }*/
                    
                    DTOFuncionario nuevoFuncionario = new DTOFuncionario(json.get("identificacion").getAsInt(), json.get("nombre").getAsString(), json.get("apellido1").getAsString(), json.get("apellido2").getAsString(), json.get("discapacidad").getAsBoolean(), json.get("telefono").getAsInt(), json.get("correo").getAsString(), json.get("correoalterno").getAsString(), true, TFuncionario.valueOf(json.get("tipofuncionario").getAsString()),(Departamento) DAODepartamentoImpl.getInstance().get(json.get("departamento").getAsString()));
                    
                    
                    
                    controller.agregarFuncionario(nuevoFuncionario);
                    res.status(201);
                    return "Nuevo usuario agregado";
                } catch (JsonParseException ex){
                    res.status(400);
                    return "El objeto JSON no es valido";
                }
            } else {
                res.status(400);
                return "El objeto JSON es obligatorio";
            }


        }, gson::toJson);

        put("/actualizarfuncionario",(req,res)->{
            if(req.body() != null){
                try{
                    JsonObject json = new JsonParser().parse(req.body()).getAsJsonObject();

                    DTOFuncionario nuevoFuncionario = new DTOFuncionario(json.get("identificacion").getAsInt(), json.get("nombre").getAsString(), json.get("apellido1").getAsString(), json.get("apellido2").getAsString(), json.get("discapacidad").getAsBoolean(), json.get("telefono").getAsInt(), json.get("correo").getAsString(), json.get("correoalterno").getAsString(), true, TFuncionario.valueOf(json.get("tipofuncionario").getAsString()),(Departamento) DAODepartamentoImpl.getInstance().get(json.get("departamento").getAsString()));
                    
                    controller.actualizarFuncionario(nuevoFuncionario);
                    res.status(201);
                    return "Usuario actualizado";
                } catch (JsonParseException ex){
                    res.status(400);
                    return "El objeto JSON no es valido";
                }
            }else {
                res.status(400);
                return "El objeto JSON es obligatorio";
            }
        }, gson::toJson);

        delete("/deletefuncionario/:cedula", (req, res)-> {
                
                if (controller.eliminarFuncionario(Integer.valueOf(req.params(":cedula")))) {//registro existe
                    res.status(200);
                    return controller.getDtoFuncionario();
                } else {//registro no existe
                    res.status(404); // 404 Not found
                    return "Funcionario no encontrado";
                }
                
        }, gson::toJson);
    
    
    
    
    }
}
    
    
    
    
    //USUARIO
    
    
    //FUNCIONARIO
    
    //ESTACIONAMIENTO
    
    //PROPIO
    
    //CONTRATADO
    
    
    
    
    



