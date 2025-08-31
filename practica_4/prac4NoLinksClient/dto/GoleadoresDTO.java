package es.unican.ss.dto;

import java.util.ArrayList;
import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name="goleadores")
@XmlAccessorType(value=XmlAccessType.FIELD)
public class GoleadoresDTO {

	//ATRIBUTOS
	
	@XmlElement(name = "goleador")
	private List<GoleadorDTO> goleadoresDTO = new ArrayList<GoleadorDTO>();
	
	// CONSTRUCTORES
	
	public GoleadoresDTO() {}
	
	public GoleadoresDTO(List<GoleadorDTO> goleadoresDTO) {
		this.goleadoresDTO = goleadoresDTO;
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
