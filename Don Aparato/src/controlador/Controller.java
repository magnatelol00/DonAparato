package controlador;

import datos.DatosCompra;
import datos.DatosUsuario;
import modelo.Procesos;
import modelo.dto.CompraDTO;
import modelo.dto.ProductoDTO;
import modelo.dto.UsuarioDTO;
import vista.VentanaCliente;
import vista.VentanaCompra;
import vista.VentanaPrincipal;
import vista.VentanaProducto;

public class Controller {

    VentanaPrincipal miVentanaPrincipal;
    VentanaCliente miVentanaCliente;
    VentanaProducto miVentanaProducto;
    VentanaCompra miVentanaCompra;
    Procesos miProcesos;
    ProductoDTO productoTemp;
    UsuarioDTO usuarioTemp;

    public void setVentanaPrincipal(VentanaPrincipal miVentanaPrincipal) {
        this.miVentanaPrincipal = miVentanaPrincipal;
    }

    public void setVentanaCliente(VentanaCliente miVentanaCliente) {
        this.miVentanaCliente = miVentanaCliente;
    }

    public void setVentanaProducto(VentanaProducto miVentanaProducto) {
        this.miVentanaProducto = miVentanaProducto;
    }

    public void setVentanaCompra(VentanaCompra miVentanaCompra) {
        this.miVentanaCompra = miVentanaCompra;
    }

    public void setProcesos(Procesos miProcesos) {
        this.miProcesos = miProcesos;
    }

    public void mostrarVentanaPrincipal() {
        miVentanaPrincipal.setVisible(true);
    }

    public void mostrarVentanaCliente() {
        miVentanaCliente.setVisible(true);
    }

    public void mostrarVentanaProducto() {
        miVentanaProducto.setVisible(true);
    }

    public void mostrarVentanaCompra() {
        miVentanaCompra.setVisible(true);
    }

    public void calcularDescuento(CompraDTO miCompra) {
        miProcesos.calcularDescuento(miCompra);
    }

    public void registrarCliente(UsuarioDTO miUsuario) {
        miProcesos.listUsuario.add(miUsuario);
        miVentanaPrincipal.habilitarBtnProducto();
        this.usuarioTemp = miUsuario;

        // Guardar en base de datos
        DatosUsuario datosUsuario = new DatosUsuario();
        datosUsuario.guardarUsuario(miUsuario);
    }

    public void registrarProducto(ProductoDTO miNuevoProducto) {
        this.productoTemp = miNuevoProducto;
        miVentanaPrincipal.habilitarBtnCompra();
    }

    public void realizarCompra() {
        CompraDTO miCompra = new CompraDTO(usuarioTemp, productoTemp, 0, 0);
        miProcesos.calcularDescuento(miCompra);
        miProcesos.listCompra.add(miCompra);

        // Guardar en base de datos
        DatosCompra datosCompra = new DatosCompra();
        datosCompra.guardarCompra(miCompra);

        miVentanaCompra.mostrarResultado(
            usuarioTemp.getNombre(),
            usuarioTemp.getTipo(),
            miCompra.getMiProducto().getPrecioUnitario() * miCompra.getMiProducto().getCantidad(),
            miCompra.getDescuento(),
            miCompra.getPrecioFinal());
    }

    public void mostrarDatosUsuario() {
        if (usuarioTemp == null) {
            miVentanaCompra.mostrarDatos("Los campos se encuentran vacíos");
        } else {
            miVentanaCompra.mostrarDatos(
                "Nombre: " + usuarioTemp.getNombre() + "\n" +
                "Apellido: " + usuarioTemp.getApellido() + "\n" +
                "Edad: " + usuarioTemp.getEdad() + "\n" +
                "Teléfono: " + usuarioTemp.getTelefono() + "\n" +
                "Tipo: " + usuarioTemp.getTipo()
            );
        }
    }
}