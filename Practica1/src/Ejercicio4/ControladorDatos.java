package Ejercicio4;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JOptionPane;

public class ControladorDatos implements ActionListener{
	private VPDatos vpd = new VPDatos();

	public ControladorDatos(VPDatos vpd) {
		super();
		this.vpd = vpd;
	}



	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource().equals(vpd.getBtnEnviar())) {
			JOptionPane.showMessageDialog(vpd, "Datos enviados", "Datos Enviados", JOptionPane.INFORMATION_MESSAGE);
		}
		
	}

}
