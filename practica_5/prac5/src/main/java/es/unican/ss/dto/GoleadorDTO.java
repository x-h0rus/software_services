package es.unican.ss.dto;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;

import es.unican.ss.dominio.Jugador;

/**
 * Clase que representa a un goleador.
 * @author Adrian Garcia Cubas
 *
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
	
	// CONSTRUCTOR
	
	public GoleadorDTO() {}
	
	public GoleadorDTO(Jugador j) {
		this.nombre = j.getNombre();
		this.numGoles = j.getNumGoles();
		this.equipo = j.getEquipo();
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
}
