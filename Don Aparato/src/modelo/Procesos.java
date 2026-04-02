package modelo;
import java.awt.Color;

import java.util.ArrayList;
import controlador.Controller;
import modelo.dto.UsuarioDTO;
import modelo.dto.CompraDTO;

public class Procesos {

	Controller miController;
	public ArrayList<UsuarioDTO> listUsuario;
	public ArrayList<CompraDTO> listCompra;
	
	double total;
	double descuento;
	double precioFinal;
	
	public Procesos () {
		listUsuario = new ArrayList<UsuarioDTO>();
		listCompra = new ArrayList<CompraDTO>();
		
	}
	
	public void calcularDescuento(CompraDTO miCompra) {
		
		switch( miCompra.getMiUsuario().getTipo()) {
		
		
		
				case "A":
					
					calcular(0.40,miCompra);
					 			
					break;
				
				case "B":
					calcular(0.20, miCompra);
					break;
				
				case "C":
					calcular(0.10, miCompra );
					break;
				
				default:
					calcular(0,miCompra);				
					break;
			
			}
		
		
		}
	
	private void calcular(double porc, CompraDTO miCompra) {
		 total = miCompra.getMiProducto().getPrecioUnitario() * miCompra.getMiProducto().getCantidad();
		 descuento = total * porc;
		 precioFinal = total - descuento;
		miCompra.setDescuento(descuento);
		miCompra.setPrecioFinal(precioFinal);
		System.out.println("El precio total con el "+(porc*100)+"% de descuento es");
	}

	public void setController (Controller miController) {
		this.miController = miController;
	
	}
}