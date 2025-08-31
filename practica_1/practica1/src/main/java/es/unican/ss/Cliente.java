package es.unican.ss;

import java.util.LinkedList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlID;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "CLIENTE")
public class Cliente {

	//ATRIBUTOS
	
	@XmlAttribute(name = "id", required = true)
    @XmlID
    private String id;
    @XmlAttribute(name = "nombre", required = true)
    private String nombre;
    @XmlAttribute(name = "dni", required = true)
    private String dni;
    @XmlAttribute(name = "email", required = true)
    private String email;

    private List<Seguro> seguros;
    private List<Parte> partes;
    
    
    //CONSTRUCTORES
    public Cliente() {
    	this.seguros = new LinkedList<Seguro>();
    	this.partes = new LinkedList<Parte>();
    }
    public Cliente(String id, String nombre, String dni,
    		String email) {
    	
    	this.id = id;
    	this.nombre = nombre;
    	this.dni = dni;
    	this.email = email;
    	this.seguros = new LinkedList<Seguro>();
    	this.partes = new LinkedList<Parte>();
    }
    
    //GETTERS Y SETTERS
    public List<Seguro> getSeguro() {
        return this.seguros;
    }
   
    public List<Parte> getPartes() {
        return this.partes;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    @Override
    public String toString() {
    	return "DNI: " + this.getDni() + ", Precio total seguros: "
    			+ calculaPrecioSeguros() + "\n";
    }
}
