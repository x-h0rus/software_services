package es.unican.ss.dominio;

import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlID;

@XmlAccessorType(XmlAccessType.FIELD)
public class Grupo {
	
	// ATRIBUTOS
	
	@XmlElement(name = "id", required = true)
	@XmlID
	private String numeroGrupo;
	
	@XmlElement(name = "equipo", required = true)
	private List<Equipo> equipos;
	
	// GETTERS
	
	public String getNumeroGrupo() {
		return numeroGrupo;
	}
	public List<Equipo> getEquipos() {
		return equipos;
	}
	
	// SETTERS
	
	public void setNumeroGrupo(String numeroGrupo) {
		this.numeroGrupo = numeroGrupo;
	}
	public void setEquipos(List<Equipo> equipos) {
		this.equipos = equipos;
	}
	
	
}
