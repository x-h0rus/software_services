package es.unican.ss;

import java.util.LinkedList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlRootElement(name = "empresa")
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "EMPRESA")
public class Empresa {

	//ATRIUTOS
	
    private List<Cliente> clientes;

    //CONSTRUCTORES
    
    public Empresa() {
    	this.clientes = new LinkedList<Cliente>();
    }
    public Empresa(List<Cliente> clientes) {
    	this.clientes = clientes;
    }
     
    //GETTERS
   
    public List<Cliente> getClientes() {
        return this.clientes;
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
