
package controller;

import model.TRol;

/**
 *
 * @author JacobPG
 */
public class DTOUser {
    private String username;
    private String password;
    private TRol rol;
    private Boolean notificarAlterno;

    public DTOUser() {
    }

    public DTOUser(String username, String password, TRol rol, Boolean notificarAlterno) {
        this.username = username;
        this.password = password;
        this.rol = rol;
        this.notificarAlterno = notificarAlterno;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public TRol getRol() {
        return rol;
    }

    public void setRol(TRol rol) {
        this.rol = rol;
    }

    public Boolean getNotificarAlterno() {
        return notificarAlterno;
    }

    public void setNotificarAlterno(Boolean notificarAlterno) {
        this.notificarAlterno = notificarAlterno;
    }
   
    

}
