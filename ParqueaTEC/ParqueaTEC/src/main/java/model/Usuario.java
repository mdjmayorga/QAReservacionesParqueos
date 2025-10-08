
package model;

/**
 *
 * @author JacobPG
 */
public class Usuario {
    private String username;
    private String password;
    private TRol rol;
    private Boolean notificarAlterno;

    public Usuario(String username, String password, TRol rol, Boolean notificarAlterno) {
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
    
    
    public static String generatePassword() {
        
        String NUMEROS = "0123456789";
 
	String MAYUSCULAS = "ABCDEFGHIJKLMNÑOPQRSTUVWXYZ";
 
	String MINUSCULAS = "abcdefghijklmnnopqrstuvwxyz";
 
	String ESPECIALES = "-+¿?¡!()&$#|=~*_";
        
        String key = NUMEROS + MAYUSCULAS + MINUSCULAS + ESPECIALES;
        
        
        String pswd = "";

        for (int i = 0; i < 10; i++) {
                pswd+=(key.charAt((int)(Math.random() * key.length())));
        }

        return pswd;
	}
    
    

}
