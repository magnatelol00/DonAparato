package modelo.dto;

public class UsuarioDTO {
	
	private int documento;
	private String nombre;
	private String apellido;
	private int edad;
	private double telefono;
	private String tipo;
	
	




	public UsuarioDTO(int documento, String nombre, String apellido, int edad, double telefono, String tipo) {
		super();
		this.documento = documento;
		this.nombre = nombre;
		this.apellido = apellido;
		this.edad = edad;
		this.telefono = telefono;
		this.tipo = tipo;
	}


	




	public int getDocumento() {
		return documento;
	}





	public void setDocumento(int documento) {
		this.documento = documento;
	}





	public String getNombre() {
		return nombre;
	}





	public void setNombre(String nombre) {
		this.nombre = nombre;
	}





	public String getApellido() {
		return apellido;
	}





	public void setApellido(String apellido) {
		this.apellido = apellido;
	}





	public int getEdad() {
		return edad;
	}





	public void setEdad(int edad) {
		this.edad = edad;
	}





	public double getTelefono() {
		return telefono;
	}





	public void setTelefono(double telefono) {
		this.telefono = telefono;
	}





	public String getTipo() {
		return tipo;
	}





	public void setTipo(String tipo) {
		this.tipo = tipo;
	}





	@Override
	public String toString() {
		return "UsuarioDTO [doucumento=" + documento + ", nombre=" + nombre + ", telefono=" + telefono + ", edad="
				+ edad + ", tipo=" + tipo + "]";
	}
	

}
