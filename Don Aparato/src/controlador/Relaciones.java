package controlador;

import modelo.Procesos;
import vista.VentanaPrincipal;
import vista.VentanaCliente;
import vista.VentanaCompra;
import vista.VentanaProducto;

public class Relaciones {
	
	
	public Relaciones() {
		
		//instancias unicas
		VentanaPrincipal miVentanaPrincipal = new VentanaPrincipal();
		VentanaCliente miVentanaCliente = new VentanaCliente();
		VentanaCompra miVentanaCompra = new VentanaCompra();
		VentanaProducto miVentanaProducto = new VentanaProducto();
		Procesos miProcesos = new Procesos();
		Controller miController = new Controller();
		
		
		
		// relacionar con el controller 
		miVentanaPrincipal.setController(miController);
		miVentanaCliente.setController(miController);
		miVentanaProducto.setController(miController);
		miVentanaCompra.setController(miController);
		miProcesos.setController(miController);


		miController.setVentanaPrincipal(miVentanaPrincipal);
		miController.setVentanaCliente(miVentanaCliente);
		miController.setVentanaProducto(miVentanaProducto);
		miController.setVentanaCompra(miVentanaCompra);
		miController.setProcesos(miProcesos);
		
		miController.mostrarVentanaPrincipal();
		
	}

	
	

	
	
}

