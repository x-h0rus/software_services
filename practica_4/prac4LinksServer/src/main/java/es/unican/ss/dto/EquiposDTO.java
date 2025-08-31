package es.unican.ss.dto;

import java.util.ArrayList;
import java.util.List;

import javax.ws.rs.core.UriInfo;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

import es.unican.ss.dominio.Equipo;
import es.unican.ss.rest.AtomLink;

/**
 * Clase que representa un conjunto de equipos.
 * @author Adrian Garcia Cubas
 */
@XmlRootElement(name="equipos")
@XmlAccessorType(value=XmlAccessType.FIELD)
public class EquiposDTO {
	
	// ATRIBUTOS
	
	@XmlElement
	private AtomLink self;
	@XmlElement
	private AtomLink previous;
	@XmlElement
	private AtomLink next;
	
	@XmlElement(name = "equipo")
	private List<EquipoDTO> equiposDTO = new ArrayList<EquipoDTO>();

	// CONSTRUCTORES
	
	public EquiposDTO() {}
	
	public EquiposDTO(List<Equipo> equipos, UriInfo uriInfo, int index) {
		equiposDTO.clear();
		self = new AtomLink("equipos",  uriInfo.getAbsolutePathBuilder().build() + "?index=" + index);
		
		//Sacamos los equipos de 3 en 3
		if(index < (equipos.size()/3)) { // Para las paginas llena de equipos
			for(int i = index*3; i < (index*3) + 3; i++) {
				EquipoDTO equipoDTO = new EquipoDTO(equipos.get(i), uriInfo);
				equiposDTO.add(equipoDTO);
			}
		} else if(equipos.size()%3 == 0 && index == (equipos.size()/3)){ // Cuando la ultima pagina se llena
			for(int i = index*3; i < (index*3) + 3; i++) {
				EquipoDTO equipoDTO = new EquipoDTO(equipos.get(i), uriInfo);
				equiposDTO.add(equipoDTO);
			}
		} else if(equipos.size()%3 == 1 && index == (equipos.size()/3)) { // Cuando la ultima pagina tiene 1 de 3
			for(int i = index*3; i < (index*3) + 1; i++) {
				EquipoDTO equipoDTO = new EquipoDTO(equipos.get(i), uriInfo);
				equiposDTO.add(equipoDTO);
			}
		} else if(equipos.size()%3 == 2 && index == (equipos.size()/3)){ // Cuando la ultima pagina tiene 2 de 3
			for(int i = index*3; i < (index*3) + 2; i++) {
				EquipoDTO equipoDTO = new EquipoDTO(equipos.get(i), uriInfo);
				equiposDTO.add(equipoDTO);
			}
		} 
		
		//Si el indice es mayor que 0, hay paginas previas
		if(index > 0) {
			previous = new AtomLink("equipos",  uriInfo.getAbsolutePathBuilder().build() + "?index=" + (index-1));
		}
		
		// En la ultima pagina no hay next
		if(index < equipos.size()/3) {
			next = new AtomLink("equipos",  uriInfo.getAbsolutePathBuilder().build() + "?index=" + (index+1));
		}
	}

	//GETTERS

	public List<EquipoDTO> getEquiposDTO() {
		return equiposDTO;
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

	//SETTERS
	

	public void setEquiposDTO(List<EquipoDTO> equiposDTO) {
		this.equiposDTO = equiposDTO;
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
