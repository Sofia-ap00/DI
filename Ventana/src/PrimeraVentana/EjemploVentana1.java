package PrimeraVentana;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JTextField;

public class EjemploVentana1 extends JFrame {

	 public static void main(String[] args) {
		 // Crear una nueva ventana JFrame
		 JFrame frame = new JFrame("Mi Primera Ventana");
		 frame.setLayout(new FlowLayout()); // Usar FlowLayout para la disposición de los componentes
		 frame.setSize(300, 200); // Tamaño de la ventana
		 frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Cerrar la aplicación cuando se cierre la ventana
		 // Crear un botón
		 JButton button = new JButton("Haz clic aquí");
		 //button.setBackground(#FF2900);
		 
		 JButton button2 = new JButton("Nuevo boton");

		 // Crear un campo de texto
		 JTextField textField = new JTextField(20); // Campo de texto con 20 columnas
		 // Agregar el campo de texto y el botón a la ventana
		 frame.add(textField);
		 frame.add(button);
		 frame.add(button2);
		 
		 // Añadir un ActionListener para manejar el evento de clic del botón
		 button.addActionListener(presionarBoton(textField));
		 
		 button2.addActionListener(presionarBoton(textField));
		 
		 // Hacer la ventana visible
		 frame.setVisible(true);
		 }

	 private static ActionListener presionarBoton(JTextField textField) {
		return new ActionListener() {
		 public void actionPerformed(ActionEvent e) {
		 textField.setText("¡Botón presionado!"); // Cambiar el texto cuando se haga clic
		 }
		 };
	 }
		}
