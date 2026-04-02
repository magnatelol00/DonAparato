package vista;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import controlador.Controller;
import modelo.dto.UsuarioDTO;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.SwingConstants;
import java.awt.Font;

public class VentanaCliente extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField documento,nombre,apellido,edad,telefono,tipo;
	private JButton registrar;
	Controller miController;
	private JLabel lblNewLabel_2;

	

	
	
	public VentanaCliente() {
	    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	    setSize(500, 350);
	    setLocationRelativeTo(null);
	    iniciarComponentes();
	}



	private void iniciarComponentes() {
		// TODO Auto-generated method stub
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(null);
		setContentPane(contentPane);
		
		JLabel lblNewLabel = new JLabel("RegistrarCliente");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setBounds(119, 10, 220, 27);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Nombre");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblNewLabel_1.setBounds(33, 109, 44, 12);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_1_1 = new JLabel("Apellido");
		lblNewLabel_1_1.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblNewLabel_1_1.setBounds(33, 131, 44, 27);
		contentPane.add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_1_2 = new JLabel("Edad");
		lblNewLabel_1_2.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblNewLabel_1_2.setBounds(33, 166, 44, 12);
		contentPane.add(lblNewLabel_1_2);
		
		JLabel lblNewLabel_1_3 = new JLabel("Telefono");
		lblNewLabel_1_3.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblNewLabel_1_3.setBounds(33, 188, 56, 21);
		contentPane.add(lblNewLabel_1_3);
		
		JLabel lblNewLabel_1_4 = new JLabel("Tipo");
		lblNewLabel_1_4.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblNewLabel_1_4.setBounds(33, 219, 44, 15);
		contentPane.add(lblNewLabel_1_4);
		
		nombre = new JTextField();
		nombre.setBounds(102, 107, 96, 18);
		contentPane.add(nombre);
		nombre.setColumns(10);
		
		apellido = new JTextField();
		apellido.setColumns(10);
		apellido.setBounds(102, 136, 96, 18);
		contentPane.add(apellido);
		
		edad = new JTextField();
		edad.setColumns(10);
		edad.setBounds(102, 164, 96, 18);
		contentPane.add(edad);
		
		telefono = new JTextField();
		telefono.setColumns(10);
		telefono.setBounds(102, 190, 96, 18);
		contentPane.add(telefono);
		
		tipo = new JTextField();
		tipo.setColumns(10);
		tipo.setBounds(102, 218, 96, 18);
		contentPane.add(tipo);
		
		registrar  = new JButton("Registrar");
		registrar.setBounds(302, 163, 84, 20);
		registrar.addActionListener(this);
		contentPane.add(registrar);
		
		lblNewLabel_2 = new JLabel("Documento");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblNewLabel_2.setBounds(10, 87, 67, 12);
		contentPane.add(lblNewLabel_2);
		
		documento = new JTextField();
		documento.setColumns(10);
		documento.setBounds(102, 85, 96, 18);
		contentPane.add(documento);

	}



	@Override
	public void actionPerformed(ActionEvent e) {
	    if(e.getSource() == registrar) {
	        int miDocumento = Integer.parseInt(documento.getText());
	        String miNombre = nombre.getText();
	        String miApellido = apellido.getText();
	        int miEdad = Integer.parseInt(edad.getText());
	        double miTelefono = Double.parseDouble(telefono.getText());
	        String miTipo = tipo.getText();

	        UsuarioDTO miUsuario = new UsuarioDTO(miDocumento,miNombre,miApellido,miEdad,miTelefono,miTipo);
	        miController.registrarCliente(miUsuario);
	        this.setVisible(false);

	    }
	}

	public void setController(Controller miController) {
	    this.miController = miController;
	}
}