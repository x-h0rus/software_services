package es.unican.ss.bus;

import es.unican.ss.exceptions.DatosNoDisponibles;
import es.unican.ss.exceptions.ParadaNoValida;

public class Client {
	
	public static void main(String[] args) {
		SSEstimacionParadasTUS estimacionParadasService = new SSEstimacionParadasTUS();
		TimeEstimation estimacion = new TimeEstimation();
		try {
			estimacion = estimacionParadasService.getStop("AVENIDA VICENTE TRUEBA 8", "61");
			System.out.println(estimacion.toString());
		} catch(ParadaNoValida e) {
			e.printStackTrace();
		} catch(DatosNoDisponibles e) {
			e.printStackTrace();
		}
	}
}
