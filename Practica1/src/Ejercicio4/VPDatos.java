package Ejercicio4;

import javax.swing.JFrame;
import javax.swing.JLabel;


import javax.swing.JButton;
import javax.swing.JTextField;

public class VPDatos extends JFrame {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JTextField txtNombre;
	private JTextField txtApellidos;
	private JLabel lblNombre;
	private JLabel lblApellidos;
	private JButton btnEnviar;
	
	public JButton getBtnEnviar() {
		return btnEnviar;
	}
	
	
	
	public VPDatos() {
		super("Introducir Datos");
		setSize(335, 255);
		
		initComponents();
	}
	private void initComponents() {
		getContentPane().setLayout(null);
		
		lblNombre = new JLabel("Nombre:");
		lblNombre.setBounds(25, 48, 46, 14);
		getContentPane().add(lblNombre);
		
		lblApellidos = new JLabel("Apellidos");
		lblApellidos.setBounds(25, 101, 46, 14);
		getContentPane().add(lblApellidos);
		
		btnEnviar = new JButton("Enviar");
		btnEnviar.setBounds(194, 184, 89, 23);
		getContentPane().add(btnEnviar);
		
		txtNombre = new JTextField();
		txtNombre.setBounds(116, 45, 86, 20);
		getContentPane().add(txtNombre);
		txtNombre.setColumns(10);
		
		txtApellidos = new JTextField();
		txtApellidos.setBounds(116, 98, 86, 20);
		getContentPane().add(txtApellidos);
		txtApellidos.setColumns(10);
	}



	public void setControlador(ControladorDatos cd) {
		btnEnviar.addActionListener(cd);
		
	}
}
