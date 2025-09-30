package PrimeraVentana;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;



public class VentanaDialog extends JFrame {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	static final String CANCELAR = "Has cancelado.";
	static final String ACEPTAR = "Has aceptado.";
	private static JButton okButton;
	private static JButton cancelButton;

	public static JButton getOkButton() {
		return okButton;
	}

	public static JButton getCancelButton() {
		return cancelButton;
	}

	public static void main(String[] args) {
		// Crear el JFrame (ventana principal)
		JFrame frame = new JFrame("Ejemplo de JDialog");

		// Configurar el tamaño del JFrame
		frame.setSize(300, 150);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setLayout(new FlowLayout());

		// Crear el botón que abrirá el diálogo
		JButton showDialogButton = new JButton("Mostrar Diálogo");

		// Acción para mostrar el diálogo cuando se haga clic en el botón
		showDialogButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// Llamar al método para mostrar el diálogo
				showCustomDialog(frame);
			}
		});

		// Añadir el botón al JFrame
		frame.add(showDialogButton);

		// Hacer visible el JFrame
		frame.setVisible(true);
	}

	// Método para mostrar el JDialog personalizado
	private static void showCustomDialog(JFrame parentFrame) {
		// Crear el JDialog de Confrmación
		JDialog dialog = new JDialog(parentFrame, "Confirmación", true);
		dialog.setSize(50, 90);
		// "true" hace que el diálogo sea modal (bloquea la ventana principal)

		// Configurar el tamaño del diálogo
		dialog.setSize(250, 150);
		dialog.setLayout(new FlowLayout());

		// Crear la etiqueta del mensaje
		JLabel messageLabel = new JLabel("¿Desea continuar?");
		dialog.add(messageLabel);

		// Crear los botones de Aceptar y Cancelar
		okButton = new JButton("Aceptar");
		cancelButton = new JButton("Cancelar");
		
		if(okButton.getText().equals(ACEPTAR))

		// Acción para el botón "Aceptar"
		okButton.addActionListener(new ActionListener() {
			@Override
			
			public void actionPerformed(ActionEvent e) {
				JOptionPane.showMessageDialog(parentFrame, ACEPTAR);
				dialog.dispose(); // Cerrar el diálogo
			}
		});

		// Acción para el botón "Cancelar"
		cancelButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				JOptionPane.showMessageDialog(parentFrame, CANCELAR);
				dialog.dispose(); // Cerrar el diálogo
			}
		});

		// Añadir los botones al diálogo
		dialog.add(okButton);
		dialog.add(cancelButton);

		// Mostrar el diálogo
		dialog.setVisible(true);
	}
}