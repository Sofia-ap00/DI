package Ejercicio1;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class ControladorPago implements ActionListener {
	
	private ConfirmacionPago cp;
	private VRealizarCompra rp;
	
	public ControladorPago(ConfirmacionPago cp, VRealizarCompra rp) {
		super();
		this.cp = cp;
		this.rp = rp;
	}



	@Override
	public void actionPerformed(ActionEvent e) {
		
		
		if(e.getSource().equals(cp.getBtnAceptar())) {
			
			cp.setVisible(false);
			
			rp.setVisible(true);
			
		}else if (e.getSource().equals(cp.getBtnCancelar())) {
			
			cp.dispose();
		}else if(e.getSource().equals(rp.getBtnPagar())) {
			rp.dispose();
		}

	}

}
