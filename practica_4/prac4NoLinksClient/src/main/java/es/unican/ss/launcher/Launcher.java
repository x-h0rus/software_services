package es.unican.ss.launcher;


import java.io.IOException;

import javax.ws.rs.client.Client;
import javax.ws.rs.client.ClientBuilder;
import javax.ws.rs.client.Entity;
import javax.ws.rs.client.WebTarget;
import javax.ws.rs.core.MediaType;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;

import org.xml.sax.SAXException;

import es.unican.ss.dominio.Equipo;
import es.unican.ss.handler.JornadaHandler;

/**
 * Launcher del cliente que actualiza los datos de la liga
 * con la jprnada 37
 * 
 * @author Adrian Garcia Cubas
 *
 */
public class Launcher {

	public static void main(String[] args) {

		SAXParserFactory factory = SAXParserFactory.newInstance();
		JornadaHandler handler = new JornadaHandler();

		try {
			SAXParser saxParser = factory.newSAXParser();
			saxParser.parse("C:\\Users\\Adrid\\Desktop\\4_curso\\ss\\laboratorio\\practica_4\\auxiliar\\jornada37.xml", handler);

		} catch (ParserConfigurationException e) {
			e.printStackTrace();
		} catch (SAXException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}

		//Creamos el cliente
		Client client = ClientBuilder.newClient();

		// Creamos el WebTarget base (raíz del servicio o recurso raíz)
		WebTarget base = client.target("http://localhost:8080/PrimeraRFEF");
		// Recurso Racing
		WebTarget resource;

		for(Equipo e : handler.getEquipos()) {
			resource = base.path("equipos/" + e.getNombre());
			resource.request(MediaType.APPLICATION_JSON).put(Entity.json(e));
		}
	}
}
