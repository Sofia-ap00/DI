package Ejercicio1;

import java.awt.Dimension;
import java.awt.Toolkit;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JRadioButton;
import javax.swing.JButton;
import javax.swing.ButtonGroup;

public class VRealizarCompra extends JFrame {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private final ButtonGroup btgMetodoPago = new ButtonGroup();
	private JLabel lblFormaPago;
	private JRadioButton rdbtnTransferencia;
	private JRadioButton rdbtnTarjeta;
	private JRadioButton rdbtnPaypal;
	
	public JButton getBtnPagar() {
		return btnPagar;
	}


	private JButton btnPagar;
	
	
	public VRealizarCompra() {
		super("Realizar Pago");
		
		getContentPane().setLayout(null);
		
		initComponents();

		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setSize(ConfirmacionPago.ANCHO, ConfirmacionPago.ALTO);
		
		Dimension pantalla = Toolkit.getDefaultToolkit().getScreenSize();               
		setLocation((pantalla.width - this.getSize().width) / 2,  (pantalla.height - this.getSize().height) / 2); 

		
		
	}


	private void initComponents() {
		lblFormaPago = new JLabel("Método de pago");
		lblFormaPago.setBounds(22, 32, 100, 14);
		getContentPane().add(lblFormaPago);
		
		rdbtnTransferencia = new JRadioButton("Transferencia");
		btgMetodoPago.add(rdbtnTransferencia);
		rdbtnTransferencia.setBounds(307, 70, 109, 23);
		getContentPane().add(rdbtnTransferencia);
		
		rdbtnTarjeta = new JRadioButton("Tarjeta crédito/ débito");
		btgMetodoPago.add(rdbtnTarjeta);
		rdbtnTarjeta.setBounds(140, 70, 138, 23);
		getContentPane().add(rdbtnTarjeta);
		
		rdbtnPaypal = new JRadioButton("Paypal");
		btgMetodoPago.add(rdbtnPaypal);
		rdbtnPaypal.setBounds(29, 70, 109, 23);
		getContentPane().add(rdbtnPaypal);
		
		btnPagar = new JButton("Pagar");
		btnPagar.setBounds(174, 182, 89, 23);
		getContentPane().add(btnPagar);
	}
	
	public void setControlador(ControladorPago cvp) {
		btnPagar.addActionListener(cvp);

	}
}
