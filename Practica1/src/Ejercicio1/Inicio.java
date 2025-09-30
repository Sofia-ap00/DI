package Ejercicio1;

import java.awt.EventQueue;

public class Inicio {

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			
			@Override
			public void run() {
				ConfirmacionPago cp = new ConfirmacionPago();
				
				VRealizarCompra rp = new VRealizarCompra();
				
				ControladorPago cvp = new ControladorPago(cp, rp);
				
				cp.setControlador(cvp);
				rp.setControlador(cvp);
				
				cp.setVisible(true);
				
			}
		});

	}

}
