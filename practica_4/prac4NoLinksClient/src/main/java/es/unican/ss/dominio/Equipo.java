package es.unican.ss.dominio;

import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlID;

@XmlAccessorType(XmlAccessType.FIELD)
public class Equipo implements Comparable<Equipo>{

	//ATRIBUTOS
	@XmlElement(name = "nombre", required = true)
	@XmlID
	private String nombre;
	@XmlElement(name = "puntos", required = true)
	private int puntosLiga;
	@XmlElement(name = "partidosJugados", required = true)
	private int partidosJugados;
	@XmlElement(name = "partidosPerdidos", required = true)
	private int partidosPerdidos;	
	@XmlElement(name = "partidosGanados", required = true)
	private int partidosGanados;

	@XmlElement(name = "jugador")
	private List<Jugador> jugadores;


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

	public List<Jugador> getJugadores() {
		return jugadores;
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

	public void setPartidosGanados(int partidosGanados) {
		this.partidosGanados = partidosGanados;
	}
	
	public void setPartidosJugados(int partidosJugados) {
		this.partidosJugados = partidosJugados;
	}

	public void setJugadores(List<Jugador> jugadores) {
		this.jugadores = jugadores;
	}

	//Metodos Auxiliares

	public int compareTo(Equipo o){
		if(this.getPuntosLiga() < o.getPuntosLiga()) {
			return 1;
		} else if(this.getPuntosLiga() == o.getPuntosLiga()) {
			return 0;
		} else {
			return -1;
		}
	}
	
	@Override
	public String toString() {
		return nombre + ", " + puntosLiga;
		
	}

}
