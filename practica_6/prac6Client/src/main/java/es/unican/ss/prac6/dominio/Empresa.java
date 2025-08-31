package es.unican.ss.prac6.dominio;

import java.util.LinkedList;
import java.util.List;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;

@Entity
public class Empresa {

	//ATRIUTOS
	@Id
	@GeneratedValue
	private long id;
	
	@OneToMany
	@JoinColumn(name="empresa_fk")
	private List<Seguro> seguros;
	@OneToMany
	@JoinColumn(name="empresa_fk")
    private List<Cliente> clientes;

    //CONSTRUCTORES
    
    public Empresa() {
    	this.clientes = new LinkedList<Cliente>();
    }
    public Empresa(List<Cliente> clientes) {
    	this.clientes = clientes;
    }
     
    //GETTERS
   
    public long getId() {
		return id;
	}
    
    public List<Cliente> getClientes() {
        return this.clientes;
    }
    
    // SETTERS
    
    public void setId(long id) {
		this.id = id;
	}
    
    public void setClientes(List<Cliente> clientes) {
		this.clientes = clientes;
	}
    
    // METODOS AUXILIARES
	
	@Override
    public String toString() {
    	String texto = "";
    	
    	for(Cliente c : getClientes()) {
    		texto += c.toString();
    	}
    	
    	return texto;
    }

}
