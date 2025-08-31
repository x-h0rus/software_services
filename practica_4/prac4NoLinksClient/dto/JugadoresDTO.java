package es.unican.ss.dto;

import java.util.ArrayList;
import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;


@XmlRootElement(name="jugadores")
@XmlAccessorType(value=XmlAccessType.FIELD)
public class JugadoresDTO {

	//ATRIBUTOS
	
	@XmlElement(name = "jugador")
	private List<JugadorDTO> jugadoresDTO = new ArrayList<JugadorDTO>();
	
	//CONSTRUCTORES
	
	public JugadoresDTO() {}
	
	public JugadoresDTO(List<JugadorDTO> jugadoresDTO) {
		this.jugadoresDTO = jugadoresDTO;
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
