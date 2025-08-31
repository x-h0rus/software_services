package es.unican.ss.dto;

import java.util.ArrayList;
import java.util.List;

import javax.ws.rs.core.UriInfo;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

import es.unican.ss.dominio.Jugador;
import es.unican.ss.rest.AtomLink;

/**
 * Clase que representa un conjunto de goleadores
 * @author Adrian Garcia Cubas
 */
@XmlRootElement(name="goleadores")
@XmlAccessorType(value=XmlAccessType.FIELD)
public class GoleadoresDTO {

	// ATRIBUTOS
	
	@XmlElement
	private AtomLink self;
	@XmlElement
	private AtomLink previous;
	@XmlElement
	private AtomLink next;

	@XmlElement(name = "goleador")
	private List<GoleadorDTO> goleadoresDTO = new ArrayList<GoleadorDTO>();

	// CONSTRUCTORES

	public GoleadoresDTO() {}

	public GoleadoresDTO(List<Jugador> jugadores, UriInfo uriInfo, int index) {
		goleadoresDTO.clear();
		self = new AtomLink("jugadores",  uriInfo.getAbsolutePathBuilder().build() + "?index=" + index);
		
		//Sacamos los jugadores de 3 en 3
		if(index < (jugadores.size()/3)) { 
			for(int i = index*3; i < (index*3) + 3; i++) { // Para las paginas llena de equipos
				GoleadorDTO GoleadorDTO = new GoleadorDTO(jugadores.get(i), uriInfo);
				goleadoresDTO.add(GoleadorDTO);
			}
		} else if(jugadores.size()%3 == 0 && index == (jugadores.size()/3)){ // Cuando la ultima pagina se llena
			for(int i = index*3; i < (index*3) + 3; i++) {
				GoleadorDTO GoleadorDTO = new GoleadorDTO(jugadores.get(i), uriInfo);
				goleadoresDTO.add(GoleadorDTO);
			}
		} else if(jugadores.size()%3 == 1 && index == (jugadores.size()/3)) { // Cuando la ultima pagina tiene 1 de 3
			for(int i = index*3; i < (index*3) + 1; i++) {
				GoleadorDTO GoleadorDTO = new GoleadorDTO(jugadores.get(i), uriInfo);
				goleadoresDTO.add(GoleadorDTO);
			}
		} else if(jugadores.size()%3 == 2 && index == (jugadores.size()/3)){ // Cuando la ultima pagina tiene 2 de 3
			for(int i = index*3; i < (index*3) + 2; i++) {
				GoleadorDTO GoleadorDTO = new GoleadorDTO(jugadores.get(i), uriInfo);
				goleadoresDTO.add(GoleadorDTO);
			}
		} 
		
		// Si el indice es mayor que 0, hay paginas previas
		if(index > 0) {
			previous = new AtomLink("goleadores",  uriInfo.getAbsolutePathBuilder().build() + "?index=" + (index-1));
		}
		
		// En la ultima pagina no hay next
		if(index < jugadores.size()/3) {
			next = new AtomLink("goleadores",  uriInfo.getAbsolutePathBuilder().build() + "?index=" + (index+1));
		}
	}

	// GETTERS

	public List<GoleadorDTO> getGoleadoresDTO() {
		return goleadoresDTO;
	}

	public AtomLink getSelf() {
		return self;
	}

	public AtomLink getPrevious() {
		return previous;
	}

	public AtomLink getNext() {
		return next;
	}
	
	// SETTERS

	public void setGoleadoresDTO(List<GoleadorDTO> goleadoresDTO) {
		this.goleadoresDTO = goleadoresDTO;
	}

	public void setSelf(AtomLink self) {
		this.self = self;
	}

	public void setPrevious(AtomLink previous) {
		this.previous = previous;
	}
	
	public void setNext(AtomLink next) {
		this.next = next;
	}

}
