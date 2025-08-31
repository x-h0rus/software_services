package es.unican.ss.prac6.dominio;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;

@Entity
public class Vehiculo {

	@Id
	@GeneratedValue
	private long id;

	protected String matricula;
	protected float potencia;
	protected boolean usoProfesional;

	//CONSTRUCTORES

	public Vehiculo() {}

	public Vehiculo(String matricula, float potencia, 
			boolean usoProfesional) {
		this.matricula = matricula;
		this.potencia = potencia;
		this.usoProfesional = usoProfesional;
	}

	//GETTERS Y SETTERS

	public String getMatricula() {
		return matricula;
	}

	public void setMatricula(String matricula) {
		this.matricula = matricula;
	}

	public float getPotencia() {
		return potencia;
	}

	public void setPotencia(float potencia) {
		this.potencia = potencia;
	}

	public boolean isUsoProfesional() {
		return usoProfesional;
	}

	public void setUsoProfesional(boolean usoProfesional) {
		this.usoProfesional = usoProfesional;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	@Override
	public boolean equals(Object o) {
		// Si el objeto no es un cliente no es lo mismo
		if(!(o instanceof Vehiculo)) {
			return false;
		}

		Vehiculo v = (Vehiculo) o;

		// Comparamos por la matricula
		if(this.matricula.equals(v.getMatricula())) {
			return true;
		} else {
			return false;
		}

	}

}
