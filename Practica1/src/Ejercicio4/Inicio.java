package Ejercicio4;

import java.awt.EventQueue;

public class Inicio {

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			
			@Override
			public void run() {
				VPDatos vpd = new VPDatos();
				ControladorDatos cd = new ControladorDatos(vpd);
				
				vpd.setControlador(cd);
				
				vpd.setVisible(true);
				
			}
		});

	}

}
