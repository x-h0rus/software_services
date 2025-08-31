package es.unican.ss.dto;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

import es.unican.ss.dominio.Equipo;

/**
 * Clase que representa a un equipo sin sus jugadores. 
 * @author Adrian Garcia Cubas
 *
 * Ha sido usado para la clasificacion
 */
@XmlType(name = "EquipoDTO")
@XmlAccessorType(value=XmlAccessType.FIELD)
public class EquipoDTO {

	// ATRIBUTOS
	
	@XmlElement(name = "nombre")
	private String nombre;
	@XmlElement(name = "puntos")
	private int puntosLiga;
	@XmlElement(name = "partidosPerdidos")
	private int partidosPerdidos;
	@XmlElement(name = "partidosJugados")
	private int partidosJugados;
	@XmlElement(name = "partidosGanados")
	private int partidosGanados;

	// CONSTRUCTOR
	
	public EquipoDTO() {}

	public EquipoDTO(Equipo equipo) {
		this.nombre = equipo.getNombre();
		this.puntosLiga = equipo.getPuntosLiga();
		this.partidosGanados = equipo.getPartidosGanados();
		this.partidosJugados = equipo.getPartidosJugados();
		this.partidosPerdidos = equipo.getPartidosPerdidos();
	}

	//GETTERS

	public String getNombre() {
		return nombre;
	}

	public int getPuntosLiga() {
		return puntosLiga;
	}

	public int getPartidosPerdidos() {
		return partidosPerdidos;
	}

	public int getPartidosJugados() {
		return partidosJugados;
	}

	public int getPartidosGanados() {
		return partidosGanados;
	}


	//SETTERS
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public void setPuntosLiga(int puntosLiga) {
		this.puntosLiga = puntosLiga;
	}

	public void setPartidosPerdidos(int partidosPerdidos) {
		this.partidosPerdidos = partidosPerdidos;
	}

	public void setPartidosJugados(int partidosJugados) {
		this.partidosJugados = partidosJugados;
	}

	public void setPartidosGanados(int partidosGanados) {
		this.partidosGanados = partidosGanados;
	}

	//METODOS AUXILIARES
	
	@Override
	public String toString() {
		return "EquipoDTO [nombre=" + nombre + ", puntosLiga=" + puntosLiga + ", partidosPerdidos=" + partidosPerdidos
				+ ", partidosJugados=" + partidosJugados + ", partidosGanados=" + partidosGanados + "]";
	}

	
	
}
