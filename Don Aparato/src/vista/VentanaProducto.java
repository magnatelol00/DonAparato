package vista;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import controlador.Controller;
import modelo.dto.ProductoDTO;

import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Font;

public class VentanaProducto extends JFrame implements ActionListener{


	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField producto,precioUnitario,cantidad;
	private JButton registrar;
	Controller miController;

	
	
	
	public VentanaProducto() {
	    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	    setSize(500, 350);
	    setLocationRelativeTo(null);
	    iniciarComponentes();
	}





	private void iniciarComponentes() {
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(null);
		setContentPane(contentPane);
		
		JLabel lblNewLabel = new JLabel("Registrar Producto");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 16));
		lblNewLabel.setBounds(143, 10, 165, 29);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Producto");
		lblNewLabel_1.setBounds(10, 93, 55, 21);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_1_1 = new JLabel("PrecioUnitario");
		lblNewLabel_1_1.setBounds(10, 132, 71, 21);
		contentPane.add(lblNewLabel_1_1);
		
		producto = new JTextField();
		producto.setBounds(75, 94, 96, 18);
		contentPane.add(producto);
		producto.setColumns(10);
		
		precioUnitario = new JTextField();
		precioUnitario.setColumns(10);
		precioUnitario.setBounds(75, 133, 96, 18);
		contentPane.add(precioUnitario);
		
		cantidad = new JTextField();
		cantidad.setBounds(75, 174, 96, 18);
		contentPane.add(cantidad);
		cantidad.setColumns(10);
		
		JLabel lblNewLabel_1_1_1 = new JLabel("Cantidad");
		lblNewLabel_1_1_1.setBounds(10, 173, 55, 21);
		contentPane.add(lblNewLabel_1_1_1);
		
		registrar = new JButton("Registrar");
		registrar.setBounds(313, 132, 84, 20);
		registrar.addActionListener(this);
		contentPane.add(registrar);
		
	}





	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource() == registrar) {
			String miProducto = producto.getText();
			double miPrecioUnitario = Double.parseDouble(precioUnitario.getText());
			int miCantidad = Integer.parseInt(cantidad.getText());
			
			ProductoDTO miNuevoProducto = new ProductoDTO(miProducto, miPrecioUnitario, miCantidad);
			miController.registrarProducto(miNuevoProducto);
			this.setVisible(false);

			
		}
		
	}
	
	public void setController(Controller miController) {
	    this.miController = miController;
	}
}
