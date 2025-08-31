package es.unican.ss.dto;

import java.util.ArrayList;
import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

import es.unican.ss.dominio.Jugador;

/**
 * Clase que sirve para almacenar una lista de jugadores 
 * @author Adrian Garcia Cubas
 *
 */
@XmlRootElement(name="jugadores")
@XmlAccessorType(value=XmlAccessType.FIELD)
public class JugadoresDTO {

	//ATRIBUTOS
	
	@XmlElement(name = "jugador")
	private List<JugadorDTO> jugadoresDTO = new ArrayList<JugadorDTO>();
	
	//CONSTRUCTORES
	
	public JugadoresDTO() {}
	
	public JugadoresDTO(List<Jugador> jugadores) {
		for(Jugador j : jugadores) {
			jugadoresDTO.add(new JugadorDTO(j));
		}
	}

	//GETTERS
	
	public List<JugadorDTO> getJugadoresDTO() {
		return jugadoresDTO;
	}

	//SETTERS

	public void setJugadoresDTO(List<JugadorDTO> jugadoresDTO) {
		this.jugadoresDTO = jugadoresDTO;
	}
	
	
}
