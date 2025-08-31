package es.unican.ss.bus;
 
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;

import javax.jws.WebService;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import javax.xml.ws.Holder;

import org.xml.sax.SAXException;

import es.unican.ss.exceptions.DatosNoDisponibles;
import es.unican.ss.exceptions.ParadaNoValida;
import es.unican.ss.wsimport.ayto.ArrayOfPasoParada;
import es.unican.ss.wsimport.ayto.Dinamica;
import es.unican.ss.wsimport.ayto.DinamicaSoap;


@WebService(endpointInterface = "es.unican.ss.bus.ISSEstimacionParadasTUS",
		targetNamespace = "http://www.unican.es/ss/SSEstimacionParadasTUS")

public class SSEstimacionParadasTUS implements ISSEstimacionParadasTUS{
	
	public String getStopId(String nameStop, String line){
		//Creamos un objeto URL
		try { 
			URL url = new URL("http://datos.santander.es/api/rest/datasets/lineas_bus_secuencia.xml");
			//Abrimos una conexion http
			HttpURLConnection connection = (HttpURLConnection) url.openConnection();
			
			connection.setRequestMethod("GET");
			//connection.setRequestProperty("Accept", "application/xml");
			
			//Recogemos la respuesta del get
			InputStream answer = connection.getInputStream();
			
			SAXParserFactory factory = SAXParserFactory.newInstance();
			SAXParser parser = factory.newSAXParser();
			SaxHandler handler = new SaxHandler(nameStop, line);
			parser.parse(answer, handler);
			
			//Obtenemos las paradas
			BusStop busStop = handler.getBusStop();
			//Comprobamos si la parada que nos pasan por parametro esta registrada
			if (busStop != null) {
				return busStop.getIdentifier();
			}
			
		} catch(MalformedURLException e) {
			e.printStackTrace();
		} catch (SAXException e) {
			e.printStackTrace();
		} catch (ProtocolException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		} catch (ParserConfigurationException e) {
			e.printStackTrace();
		}
		
		return null;
	}

	public TimeEstimation getStop(String name, String lineNumber) throws DatosNoDisponibles, ParadaNoValida {
		
		Dinamica din = new Dinamica();
		DinamicaSoap ds= din.getDinamicaSoap();
		
		Holder<Integer> status = new Holder<Integer>();
		status.value = 0;
		
		Holder<ArrayOfPasoParada> ppResult = new Holder<ArrayOfPasoParada>();
		
		String idStop = getStopId(name, lineNumber);
		if (idStop == null ) {
			throw new ParadaNoValida();
		}
		
		ds.getPasoParada(lineNumber, idStop, status, ppResult);
		
		if(ppResult.value.getPasoParada().isEmpty()) {
			throw new DatosNoDisponibles();
		}
		
		String route = ppResult.value.getPasoParada().get(0).getRuta();
		Integer min1 = ppResult.value.getPasoParada().get(0).getE1().getMinutos();
		Integer min2 = ppResult.value.getPasoParada().get(0).getE2().getMinutos();
		
		
		TimeEstimation te = new TimeEstimation(route, min1, min2);
		
		return te;
	}
}
