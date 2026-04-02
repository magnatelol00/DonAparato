package vista;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import controlador.Controller;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.Font;

public class VentanaCompra extends JFrame implements ActionListener {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JButton btnRealizarCompra, btnMostrarDatos, btnLimpiar;
    private JLabel lblNombre, lblTipo, lblTotal, lblDescuento, lblPrecioFinal;
    Controller miController;

    public VentanaCompra() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 400);
        setLocationRelativeTo(null);
        iniciarComponentes();
    }

    private void iniciarComponentes() {
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        JLabel lblTitulo = new JLabel("Realizar Compra");
        lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 16));
        lblTitulo.setBounds(150, 10, 200, 30);
        contentPane.add(lblTitulo);

        JLabel lblNombreTexto = new JLabel("Nombre:");
        lblNombreTexto.setBounds(30, 70, 100, 20);
        contentPane.add(lblNombreTexto);

        lblNombre = new JLabel("");
        lblNombre.setBounds(140, 70, 200, 20);
        contentPane.add(lblNombre);

        JLabel lblTipoTexto = new JLabel("Tipo:");
        lblTipoTexto.setBounds(30, 100, 100, 20);
        contentPane.add(lblTipoTexto);

        lblTipo = new JLabel("");
        lblTipo.setBounds(140, 100, 200, 20);
        contentPane.add(lblTipo);

        JLabel lblTotalTexto = new JLabel("Precio Total:");
        lblTotalTexto.setBounds(30, 130, 100, 20);
        contentPane.add(lblTotalTexto);

        lblTotal = new JLabel("");
        lblTotal.setBounds(140, 130, 200, 20);
        contentPane.add(lblTotal);

        JLabel lblDescuentoTexto = new JLabel("Descuento:");
        lblDescuentoTexto.setBounds(30, 160, 100, 20);
        contentPane.add(lblDescuentoTexto);

        lblDescuento = new JLabel("");
        lblDescuento.setBounds(140, 160, 200, 20);
        contentPane.add(lblDescuento);

        JLabel lblPrecioFinalTexto = new JLabel("Precio Final:");
        lblPrecioFinalTexto.setBounds(30, 190, 100, 20);
        contentPane.add(lblPrecioFinalTexto);

        lblPrecioFinal = new JLabel("");
        lblPrecioFinal.setBounds(140, 190, 200, 20);
        contentPane.add(lblPrecioFinal);

        btnRealizarCompra = new JButton("Realizar Compra");
        btnRealizarCompra.setBounds(30, 280, 130, 30);
        btnRealizarCompra.addActionListener(this);
        contentPane.add(btnRealizarCompra);

        btnMostrarDatos = new JButton("Mostrar Datos");
        btnMostrarDatos.setBounds(175, 280, 130, 30);
        btnMostrarDatos.addActionListener(this);
        contentPane.add(btnMostrarDatos);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(320, 280, 130, 30);
        btnLimpiar.addActionListener(this);
        contentPane.add(btnLimpiar);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnRealizarCompra) {
            miController.realizarCompra();
        } else if (e.getSource() == btnMostrarDatos) {
            miController.mostrarDatosUsuario();
        } else if (e.getSource() == btnLimpiar) {
            limpiar();
        }
    }

    public void mostrarResultado(String nombre, String tipo, double total, double descuento, double precioFinal) {
        lblNombre.setText(nombre);
        lblTipo.setText(tipo);
        lblTotal.setText("$" + total);
        if (descuento == 0) {
            lblDescuento.setText("No se le realiza descuento");
        } else {
            lblDescuento.setText("$" + descuento);
        }
        lblPrecioFinal.setText("$" + precioFinal);
    }

    public void mostrarDatos(String datos) {
        JOptionPane.showMessageDialog(this, datos);
    }

    public void limpiar() {
        lblNombre.setText("");
        lblTipo.setText("");
        lblTotal.setText("");
        lblDescuento.setText("");
        lblPrecioFinal.setText("");
    }

    public void setController(Controller miController) {
        this.miController = miController;
    }
}