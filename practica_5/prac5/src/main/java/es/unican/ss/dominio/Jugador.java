package es.unican.ss.dominio;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlID;

@XmlAccessorType(value=XmlAccessType.FIELD)
public class Jugador implements Comparable<Jugador>{

	// ATRIBUTOS
	
	@XmlElement(name = "nombre", required = true)
	private String nombre;
	@XmlElement(name = "dorsal", required = true)
	@XmlID
	private String dorsal;
	@XmlElement(name = "goles", required = true)
	private int numGoles;
	@XmlElement(name = "tAmarillas", required = true)
	private int numTarjetasAmarillas;
	@XmlElement(name = "tRojas", required = true)
	private int numTarjetasRojas;
	@XmlElement(name = "equipo", required = true)
	private String equipo;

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

	public String getEquipo() {
		return equipo;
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

	public void setEquipo(String equipo) {
		this.equipo = equipo;
	}
	
	// METODOS AUXILIARES

		public int compareTo(Jugador o){
			if(this.getNumGoles() < o.getNumGoles()) {
				return 1;
			} else if(this.getNumGoles() == o.getNumGoles()) {
				return 0;
			} else {
				return -1;
			}
		}
		
		@Override
	    public boolean equals(Object o) {
	        if (o instanceof Jugador) {
	            Jugador j = (Jugador) o;
	            return (j.dorsal.equals(this.dorsal));
	        }
	        return false;
	    }

		@Override
		public String toString() {
			return "Jugador [nombre=" + nombre + 
					", dorsal=" + dorsal + ", equipo=" + equipo + "]";
		}
	
		
		
}
