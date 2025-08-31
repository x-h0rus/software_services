package es.unican.ss.dto;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;

import es.unican.ss.dominio.Jugador;

/**
 * Clase que representa a un jugador sin su nombre de equipo
 * @author Adrian Garcia Cubas
 *
 */
@XmlAccessorType(value=XmlAccessType.FIELD)
public class JugadorDTO {
	
	// ATRIBUTOS
	
	@XmlElement(name = "nombre")
	private String nombre;
	@XmlElement(name = "dorsal")
	private String dorsal;
	@XmlElement(name = "goles")
	private int numGoles;
	@XmlElement(name = "tAmarillas")
	private int numTarjetasAmarillas;
	@XmlElement(name = "tRojas")
	private int numTarjetasRojas;


	//CONSTRUCTORES
	public JugadorDTO() {}

	public JugadorDTO(Jugador jugador) {
		this.nombre = jugador.getNombre();
		this.dorsal = jugador.getDorsal();
		this.numGoles = jugador.getNumGoles();
		this.numTarjetasAmarillas = jugador.getNumTarjetasAmarillas();
		this.numTarjetasRojas = jugador.getNumTarjetasRojas();
	}

	//GETTERS
	
	public String getNombre() {
		return nombre;
	}
	
	public String getDorsal() {
		return dorsal;
	}
	
	public int getNumGoles() {
		return numGoles;
	}
	
	public int getNumTarjetasAmarillas() {
		return numTarjetasAmarillas;
	}
	
	public int getNumTarjetasRojas() {
		return numTarjetasRojas;
	}
	

	
	//SETTERS
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public void setDorsal(String dorsal) {
		this.dorsal = dorsal;
	}

	public void setNumGoles(int numGoles) {
		this.numGoles = numGoles;
	}

	public void setNumTarjetasAmarillas(int numTarjetasAmarillas) {
		this.numTarjetasAmarillas = numTarjetasAmarillas;
	}

	public void setNumTarjetasRojas(int numTarjetasRojas) {
		this.numTarjetasRojas = numTarjetasRojas;
	}

	// METODOS AUXILIARES
	
	@Override
	public String toString() {
		return "JugadorDTO [nombre=" + nombre + ", dorsal=" + dorsal + ", numGoles=" + numGoles + "]";
	}

	
	
}
