package datos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import modelo.dto.CompraDTO;

public class DatosCompra {

    public void guardarCompra(CompraDTO miCompra) {
        try {
            Connection conexion = Conexion.getConexion();

            String sql = "INSERT INTO compras (documento_usuario, nombre_producto, precio_unitario, cantidad, descuento, precio_final) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, miCompra.getMiUsuario().getDocumento());
            ps.setString(2, miCompra.getMiProducto().getProducto());
            ps.setDouble(3, miCompra.getMiProducto().getPrecioUnitario());
            ps.setInt(4, miCompra.getMiProducto().getCantidad());
            ps.setDouble(5, miCompra.getDescuento());
            ps.setDouble(6, miCompra.getPrecioFinal());
            ps.executeUpdate();

            System.out.println("Compra guardada correctamente!");

        } catch (Exception e) {
            System.out.println("Error al guardar compra: " + e.getMessage());
        }
    }
}