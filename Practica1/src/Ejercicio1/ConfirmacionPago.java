package Ejercicio1;

import javax.swing.JFrame;
import javax.swing.JLabel;

import java.awt.Dimension;
import java.awt.Font;
import java.awt.Toolkit;

import javax.swing.JButton;

public class ConfirmacionPago extends JFrame {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public static final int ANCHO = 500;
	public static final int ALTO = 300;

	private JLabel lblDVenta;
	private JLabel lblProducto;
	private JLabel lblCantidad;
	private JLabel lblMonto;
	private JLabel lblNombreEvento;
	private JLabel lblNEntradas;
	private JLabel lblPrecio;
	private JLabel lblIva;
	private JLabel lblSumaIva;
	private JLabel lblTotal;
	private JLabel lblDineroTotal;
	private JButton btnCancelar;
	private JButton btnAceptar;

	public JButton getBtnCancelar() {
		return btnCancelar;
	}

	public JButton getBtnAceptar() {
		return btnAceptar;
	}

	


	
	//metodo para confirmar
	public ConfirmacionPago() {
		super("Comfirmar compra");
		
		getContentPane().setLayout(null);

		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setSize(ANCHO, ALTO);
		
		Dimension pantalla = Toolkit.getDefaultToolkit().getScreenSize();               
		setLocation((pantalla.width - this.getSize().width) / 2,  (pantalla.height - this.getSize().height) / 2); 

		
		initComponents();
		
	}

	
	
	private void initComponents() {
		

		lblDVenta = new JLabel("Detalles de venta");
		lblDVenta.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblDVenta.setBounds(22, 11, 129, 25);
		getContentPane().add(lblDVenta);

		lblProducto = new JLabel("Producto");
		lblProducto.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblProducto.setBounds(22, 59, 66, 14);
		getContentPane().add(lblProducto);

		lblCantidad = new JLabel("Cantidad");
		lblCantidad.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblCantidad.setBounds(238, 59, 66, 14);
		getContentPane().add(lblCantidad);

		lblMonto = new JLabel("Monto");
		lblMonto.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblMonto.setBounds(329, 59, 46, 14);
		getContentPane().add(lblMonto);

		lblNombreEvento = new JLabel("Gala Benéfico Fundación Héroes");
		lblNombreEvento.setBounds(22, 93, 200, 20);
		getContentPane().add(lblNombreEvento);

		lblNEntradas = new JLabel("2");
		lblNEntradas.setBounds(248, 93, 46, 14);
		getContentPane().add(lblNEntradas);

		lblPrecio = new JLabel("70€");
		lblPrecio.setBounds(329, 93, 46, 14);
		getContentPane().add(lblPrecio);

		lblIva = new JLabel("IVA 21%");
		lblIva.setBounds(248, 126, 46, 14);
		getContentPane().add(lblIva);

		lblSumaIva = new JLabel("14.70 €");
		lblSumaIva.setBounds(329, 126, 46, 14);
		getContentPane().add(lblSumaIva);

		lblTotal = new JLabel("Total: ");
		lblTotal.setBounds(248, 165, 46, 14);
		getContentPane().add(lblTotal);

		lblDineroTotal = new JLabel("169.40 €");
		lblDineroTotal.setBounds(329, 165, 63, 20);
		getContentPane().add(lblDineroTotal);

		btnCancelar = new JButton("Cancelar");
		btnCancelar.setBounds(162, 213, 89, 23);
		getContentPane().add(btnCancelar);

		btnAceptar = new JButton("Aceptar");
		btnAceptar.setBounds(303, 213, 89, 23);
		getContentPane().add(btnAceptar);
		
	}

	public void setControlador(ControladorPago cvp) {
		btnCancelar.addActionListener(cvp);
		btnAceptar.addActionListener(cvp);

	}

}
