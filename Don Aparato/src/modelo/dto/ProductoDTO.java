package modelo.dto;

public class ProductoDTO {
	
	private String producto;
	private double precioUnitario;
	private int cantidad;
	
	
	
	public ProductoDTO(String producto, double precioUnitario, int cantidad) {
		this.producto = producto;
		this.precioUnitario = precioUnitario;
		this.cantidad = cantidad;
	}






	public String getProducto() {
		return producto;
	}






	public void setProducto(String producto) {
		this.producto = producto;
	}






	public double getPrecioUnitario() {
		return precioUnitario;
	}






	public void setPrecioUnitario(double precioUnitario) {
		this.precioUnitario = precioUnitario;
	}






	public int getCantidad() {
		return cantidad;
	}






	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}






	@Override
	public String toString() {
		return "ProductoDTO [producto=" + producto + ", precioUnitario=" + precioUnitario + ", cantidad=" + cantidad
				+ "]";
	}





	
}
