package datos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import modelo.dto.UsuarioDTO;

public class DatosUsuario {
    
    public void guardarUsuario(UsuarioDTO miUsuario) {
        try {
            Connection conexion = Conexion.getConexion();
            String sql = "INSERT INTO usuarios (documento, nombre, apellido, edad, telefono, tipo) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, miUsuario.getDocumento());
            ps.setString(2, miUsuario.getNombre());
            ps.setString(3, miUsuario.getApellido());
            ps.setInt(4, miUsuario.getEdad());
            ps.setDouble(5, miUsuario.getTelefono());
            ps.setString(6, miUsuario.getTipo());
            ps.executeUpdate();
            System.out.println("Usuario guardado!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}


