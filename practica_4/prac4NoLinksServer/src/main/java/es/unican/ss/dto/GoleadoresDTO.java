package es.unican.ss.dto;

import java.util.ArrayList;
import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

import es.unican.ss.dominio.Jugador;

/**
 * Clase que representa un conjunto de goleadores
 * @author Adrian Garcia Cubas
 *
 */
@XmlRootElement(name="goleadores")
@XmlAccessorType(value=XmlAccessType.FIELD)
public class GoleadoresDTO {

	//ATRIBUTOS
	
	@XmlElement(name = "goleador")
	private List<GoleadorDTO> goleadoresDTO = new ArrayList<GoleadorDTO>();
	
	// CONSTRUCTORES
	
	public GoleadoresDTO() {}
	
	public GoleadoresDTO(List<Jugador> jugadores) {
		for(Jugador j : jugadores) {
			goleadoresDTO.add(new GoleadorDTO(j));
		}
	}

	// GETTERS
	
	public List<GoleadorDTO> getGoleadoresDTO() {
		return goleadoresDTO;
	}

	// SETTERS
	
	public void setGoleadoresDTO(List<GoleadorDTO> goleadoresDTO) {
		this.goleadoresDTO = goleadoresDTO;
	}
	
	
	
}
