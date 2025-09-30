package Ejercicio2;

import javax.swing.JFrame;

import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Toolkit;

import javax.swing.JButton;
import javax.swing.JPanel;
import java.awt.Font;

public class VCalculadora extends JFrame {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JPanel pPantalla;
	private JPanel pNumeros;
	private JButton btnDelete;
	private JButton btnC;
	private JButton btnNewButton_3;
	private JButton btnDivision;
	private JButton btn7;
	private JButton btn8;
	private JButton btn9;
	private JButton btnSuma;
	private JButton btn4;
	private JButton btn5;
	private JButton btn6;
	private JButton btnProducto;
	private JButton btn1;
	private JButton btn2;
	private JButton btn3;
	private JButton btnResta;
	private JButton btnPorcentaje;
	private JButton btn0;
	private JButton btnDeimales;
	private JButton btnTotal;

	public VCalculadora() {
		super("CALCULADORA");

		configurarFrame();

		compCalculadora();
	}

	private void configurarFrame() {
		getContentPane().setLayout(null);
		setSize(325, 525);
		
		// CÓDIGO PARA CENTRAR LA VENTANA
		// Se obtienen las dimensiones en pixels de la pantalla.       
		Dimension pantalla = Toolkit.getDefaultToolkit().getScreenSize();               
		// Una cuenta para situar la ventana en el centro de la pantalla.       
		setLocation((pantalla.width - this.getSize().width) / 2,  (pantalla.height - this.getSize().height) / 2);
	}

	private void compCalculadora() {
		pPantalla = new JPanel();
		pPantalla.setBounds(0, 0, 309, 94);
		getContentPane().add(pPantalla);

		pNumeros = new JPanel();
		pNumeros.setBounds(0, 94, 309, 392);
		getContentPane().add(pNumeros);
		pNumeros.setLayout(new GridLayout(5, 4, 0, 0));

		btnDelete = new JButton("Borrar");
		pNumeros.add(btnDelete);

		btnC = new JButton("C");
		btnC.setFont(new Font("Tahoma", Font.PLAIN, 15));
		pNumeros.add(btnC);

		btnNewButton_3 = new JButton("CE");
		btnNewButton_3.setFont(new Font("Tahoma", Font.PLAIN, 15));
		pNumeros.add(btnNewButton_3);

		btnDivision = new JButton("/");
		pNumeros.add(btnDivision);

		btn7 = new JButton("7");
		btn7.setFont(new Font("Tahoma", Font.PLAIN, 13));
		pNumeros.add(btn7);

		btn8 = new JButton("8");
		btn8.setFont(new Font("Tahoma", Font.PLAIN, 13));
		pNumeros.add(btn8);

		btn9 = new JButton("9");
		btn9.setFont(new Font("Tahoma", Font.PLAIN, 13));
		pNumeros.add(btn9);

		btnSuma = new JButton("+");
		btnSuma.setFont(new Font("Tahoma", Font.PLAIN, 15));
		pNumeros.add(btnSuma);

		btn4 = new JButton("4");
		btn4.setFont(new Font("Tahoma", Font.PLAIN, 13));
		pNumeros.add(btn4);

		btn5 = new JButton("5");
		btn5.setFont(new Font("Tahoma", Font.PLAIN, 13));
		pNumeros.add(btn5);

		btn6 = new JButton("6");
		btn6.setFont(new Font("Tahoma", Font.PLAIN, 13));
		pNumeros.add(btn6);

		btnProducto = new JButton("X");
		btnProducto.setFont(new Font("Tahoma", Font.PLAIN, 14));
		pNumeros.add(btnProducto);

		btn1 = new JButton("1");
		btn1.setFont(new Font("Tahoma", Font.PLAIN, 13));
		pNumeros.add(btn1);

		btn2 = new JButton("2");
		btn2.setFont(new Font("Tahoma", Font.PLAIN, 13));
		pNumeros.add(btn2);

		btn3 = new JButton("3");
		btn3.setFont(new Font("Tahoma", Font.PLAIN, 13));
		pNumeros.add(btn3);

		btnResta = new JButton("-");
		btnResta.setFont(new Font("Tahoma", Font.PLAIN, 15));
		pNumeros.add(btnResta);

		btnPorcentaje = new JButton("%");
		btnPorcentaje.setFont(new Font("Tahoma", Font.PLAIN, 15));
		pNumeros.add(btnPorcentaje);

		btn0 = new JButton("0");
		btn0.setFont(new Font("Tahoma", Font.PLAIN, 13));
		pNumeros.add(btn0);

		btnDeimales = new JButton(",");
		btnDeimales.setFont(new Font("Tahoma", Font.PLAIN, 15));
		pNumeros.add(btnDeimales);

		btnTotal = new JButton("=");
		btnTotal.setFont(new Font("Tahoma", Font.PLAIN, 15));
		pNumeros.add(btnTotal);
	}
}
