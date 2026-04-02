package vista;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import controlador.Controller;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import java.awt.Font;
import javax.swing.JTextArea;

public class VentanaPrincipal extends JFrame implements ActionListener{

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel lblTitulo;
	private JButton btnRegistrarCliente;
	private JButton btnRegistrarProducto;
	private JButton btnRealizarCompra;
	Controller miController;




	
	
	
	public VentanaPrincipal() {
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
		
		btnRegistrarCliente = new JButton("Cliente");
		btnRegistrarCliente .setBounds(22, 278, 84, 30);
		btnRegistrarCliente.addActionListener(this);
		contentPane.add(btnRegistrarCliente );
		
		btnRegistrarProducto = new JButton("Producto");
		btnRegistrarProducto .setEnabled(false);
		btnRegistrarProducto .setBounds(203, 278, 84, 30);
		btnRegistrarProducto.addActionListener(this);
		contentPane.add(btnRegistrarProducto );
		
		btnRealizarCompra = new JButton("Compra");
		btnRealizarCompra.setEnabled(false);
		btnRealizarCompra.setBounds(381, 278, 84, 30);
		btnRealizarCompra.addActionListener(this);
		contentPane.add(btnRealizarCompra);
		
		JLabel lblNewLabel = new JLabel("Don Aparato");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setBounds(152, 0, 152, 35);
		contentPane.add(lblNewLabel);
		
		JTextArea txtrBienvenidoAlSistema = new JTextArea();
		txtrBienvenidoAlSistema.setFont(new Font("Monospaced", Font.BOLD, 13));
		txtrBienvenidoAlSistema.setText("Bienvenido al sistema de ventas de la tienda\nde electrodomésticos Don Aparato.Por favor registre\nel cliente, luego el producto y finalmente\nrealice la compra.");
		txtrBienvenidoAlSistema.setBounds(22, 97, 441, 171);
		contentPane.add(txtrBienvenidoAlSistema);
		
		
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource() == btnRegistrarCliente) {
		    miController.mostrarVentanaCliente();
		}
		else if(e.getSource() == btnRegistrarProducto) {
		    miController.mostrarVentanaProducto();
		}
		else if(e.getSource() == btnRealizarCompra) {
		    miController.mostrarVentanaCompra();
		}
		
			
		}
		
	public void habilitarBtnProducto() {
		btnRegistrarProducto.setEnabled(true);
			
	}
	
	public void habilitarBtnCompra() {
		btnRealizarCompra.setEnabled(true);
		
			
	}
	public void setController(Controller miController) {
	    this.miController = miController;
	}
}
