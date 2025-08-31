package es.unican.ss.dominio;

import java.util.LinkedList;
import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "primeraRFEF")
@XmlAccessorType(XmlAccessType.FIELD)
public class Liga {

	// ATRIBUTOS
	
	@XmlElement(name = "grupo", required = true)
	private List<Grupo> grupos;
	
	// CONSTRUCTOR
	
	public Liga() {
		this.grupos = new LinkedList<Grupo>();
	}
	public Liga(List<Grupo> grupos) {
		this.grupos = grupos;
	}
	
	// GETTERS
	
	public List<Grupo> getGrupos() {
		return grupos;
	}
	
	// SETTERS
	
	public void setGrupos(List<Grupo> grupos) {
		this.grupos = grupos;
	} 
	
	
}
