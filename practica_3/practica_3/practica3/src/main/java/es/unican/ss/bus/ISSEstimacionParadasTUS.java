package es.unican.ss.bus;

import javax.jws.WebService;

import es.unican.ss.exceptions.DatosNoDisponibles;
import es.unican.ss.exceptions.ParadaNoValida;

@WebService(targetNamespace = "http://www.unican.es/ss/SSEstimacionParadasTUS")
public interface ISSEstimacionParadasTUS {
	public String getStopId(String name, String line);
	public TimeEstimation getStop(String name, String lineNumber) throws DatosNoDisponibles
		, ParadaNoValida;
}
