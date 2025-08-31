package es.unican.ss.dto;

import javax.ws.rs.core.UriInfo;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;

import es.unican.ss.dominio.Jugador;
import es.unican.ss.rest.AtomLink;

/**
 * Clase que representa a un goleador.
 * @author Adrian Garcia Cubas
 */
@XmlAccessorType(value = XmlAccessType.FIELD)
public class GoleadorDTO {
	
	// ATRIBUTOS
	
	@XmlElement(name = "nombre")
	private String nombre;
	@XmlElement(name = "goles")
	private int numGoles;
	@XmlElement(name = "equipo")
	private String equipo;
	
	@XmlElement
	private AtomLink self;
	
	// CONSTRUCTORES
	public GoleadorDTO() {}
	
	public GoleadorDTO(Jugador j,  UriInfo uriInfo) {
		this.nombre = j.getNombre();
		this.numGoles = j.getNumGoles();
		this.equipo = j.getEquipo();
		
		self = new AtomLink("equipo",  uriInfo.getAbsolutePathBuilder().build().toString());
	}

	// GETTERS
	
	public String getNombre() {
		return nombre;
	}

	public int getNumGoles() {
		return numGoles;
	}
	
	public String getEquipo() {
		return equipo;
	}

	public AtomLink getSelf() {
		return self;
	}
	
	//SETTERS
	
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public void setNumGoles(int numGoles) {
		this.numGoles = numGoles;
	}
	
	public void setEquipo(String equipo) {
		this.equipo = equipo;
	}
	
	public void setSelf(AtomLink self) {
		this.self = self;
	}
}
