package es.unican.ss.prac6.dominio;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;

import org.hibernate.annotations.Cascade;
import org.hibernate.annotations.CascadeType;

@Entity
public class Seguro {

	//ATRIBUTOS
	@Id
	@GeneratedValue
	private long id;
	private TipoSeguro tipoSeguro;
    
    @OneToOne
    @JoinColumn(name="vehiculo_fk")
    @Cascade(value = CascadeType.ALL)
    protected Vehiculo vehiculo;
    
    // CONSTRUCTORES
    public Seguro() {}
    public Seguro(Vehiculo vehiculo, TipoSeguro tipoSeguro){
    	this.vehiculo = vehiculo;
    	this.tipoSeguro= tipoSeguro; 
    }
    	
    //GETTERS Y SETTERS

    public float getPrecio() {
    	if(tipoSeguro.toString().toLowerCase().equals("terceros")) {
    		float precio = 200;

    		precio += (getVehiculo().getPotencia() * 1.5);

    		return precio;
    	} else if(tipoSeguro.toString().toLowerCase().equals("todoriesgo")) {
    		float precio = 600;
    		
    		precio += (getVehiculo().getPotencia() * 1.5);
    		
    		if(getVehiculo().isUsoProfesional())
    			precio += 100;
    		
    		return precio;
    	} else if(tipoSeguro.toString().toLowerCase().equals("todoriesgofranquicia")) {
    		float precio = 600;
    		
    		precio += (getVehiculo().getPotencia() * 1.5);
    		
    		if(getVehiculo().isUsoProfesional())
    			precio += 100;
    		
    		return precio;
    	} else {
    		return -1;
    	}
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }
    
    public TipoSeguro getTipoSeguro() {
    	return tipoSeguro;
    }
    
    public void setTipoSeguro(TipoSeguro ts) {
    	this.tipoSeguro = ts;
    }
}
