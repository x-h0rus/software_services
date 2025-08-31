package es.unican.ss.dto;

import java.util.ArrayList;
import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

import es.unican.ss.dominio.Equipo;

/**
 * Clase que representa un conjunto de equipos.
 * @author Adrian Garcia Cubas
 *
 */
@XmlRootElement(name="equipos")
@XmlAccessorType(value=XmlAccessType.FIELD)
public class EquiposDTO {
	
	// ATRIBUTOS
	
	@XmlElement(name = "equipo")
	private List<EquipoDTO> equiposDTO = new ArrayList<EquipoDTO>();

	// CONSTRUCTORES
	
	public EquiposDTO() {}
	
	public EquiposDTO(List<Equipo> equipos) {
		for(Equipo e : equipos) {
			equiposDTO.add(new EquipoDTO(e));
		}
	}

	//GETTERS

	public List<EquipoDTO> getEquiposDTO() {
		return equiposDTO;
	}

	//SETTERS
	

	public void setEquiposDTO(List<EquipoDTO> equiposDTO) {
		this.equiposDTO = equiposDTO;
	}
	
	
}
