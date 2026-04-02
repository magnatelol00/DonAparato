package modelo.dto;

public class CompraDTO {
	
    private UsuarioDTO miUsuario;
    private ProductoDTO miProducto;
    private double descuento;
    private double precioFinal;
	
    public CompraDTO() {}

    public CompraDTO(UsuarioDTO miUsuario, ProductoDTO miProducto, double descuento, double precioFinal) {
        this.miUsuario = miUsuario;
        this.miProducto = miProducto;
        this.descuento = descuento;
        this.precioFinal = precioFinal;
    }

    public UsuarioDTO getMiUsuario() { return miUsuario; }
    public void setMiUsuario(UsuarioDTO miUsuario) { this.miUsuario = miUsuario; }

    public ProductoDTO getMiProducto() { return miProducto; }
    public void setMiProducto(ProductoDTO miProducto) { this.miProducto = miProducto; }

    public double getDescuento() { return descuento; }
    public void setDescuento(double descuento) { this.descuento = descuento; }

    public double getPrecioFinal() { return precioFinal; }
    public void setPrecioFinal(double precioFinal) { this.precioFinal = precioFinal; }

    @Override
    public String toString() {
        return "CompraDTO [miUsuario=" + miUsuario + ", miProducto=" + miProducto +
               ", descuento=" + descuento + ", precioFinal=" + precioFinal + "]";
    }
}