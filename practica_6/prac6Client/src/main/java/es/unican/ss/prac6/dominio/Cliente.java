package es.unican.ss.prac6.dominio;

import java.util.LinkedList;
import java.util.List;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;

import org.hibernate.annotations.Cascade;
import org.hibernate.annotations.CascadeType;

@Entity
public class Cliente {

	//ATRIBUTOS

	@Id
	@GeneratedValue
	private Long id;
	private String nombre;
	private String dni;
	private String email;

	@OneToMany
	@JoinColumn(name="cliente_fk")
	@Cascade(value = CascadeType.ALL)
	private List<Seguro> seguros;
	@OneToMany
	@JoinColumn(name="cliente_fk")
	@Cascade(value = CascadeType.ALL)
	private List<Parte> partes;


	// CONSTRUCTORES
	
	public Cliente() {
		this.seguros = new LinkedList<Seguro>();
		this.partes = new LinkedList<Parte>();
	}
	public Cliente(String nombre, String dni,
			String email) {
		this.nombre = nombre;
		this.dni = dni;
		this.email = email;
		this.seguros = new LinkedList<Seguro>();
		this.partes = new LinkedList<Parte>();
	}
	
	public Cliente(String nombre, String dni,
			String email, Seguro seguro) {
		this.nombre = nombre;
		this.dni = dni;
		this.email = email;
		this.seguros = new LinkedList<Seguro>();
		seguros.add(seguro);
		this.partes = new LinkedList<Parte>();
	}

	// GETTERS
	public List<Seguro> getSeguro() {
		return this.seguros;
	}

	public List<Parte> getPartes() {
		return this.partes;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getDni() {
		return dni;
	}

	public Long getId() {
		return id;
	}
	
	// SETTERS
	
	public void setId(Long id) {
		this.id = id;
	}
	
	public void setDni(String dni) {
		this.dni = dni;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public void setSeguros(List<Seguro> seguros) {
		this.seguros = seguros;
	}

	//METODO AUXILIARES
	public float calculaPrecioSeguros() {
		float precioFinal = 0;

		for (Seguro s : this.getSeguro()) {
			precioFinal += s.getPrecio();
		}

		return precioFinal;
	}

	// Metodos auxiliares
	
	@Override
	public String toString() {
		return "DNI: " + this.getDni() + ", Precio total seguros: "
				+ calculaPrecioSeguros() + "\n";
	}
	
	@Override
	public boolean equals(Object o) {
		// Si el objeto no es un cliente no es lo mismo
		if(!(o instanceof Cliente)) {
			return false;
		}
		
		Cliente c = (Cliente) o;
		
		// Comparamos por el dni
		if(this.dni.equals(c.getDni())) {
			return true;
		} else {
			return false;
		}
		
	}
}
