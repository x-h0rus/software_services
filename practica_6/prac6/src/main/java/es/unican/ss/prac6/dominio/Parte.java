package es.unican.ss.prac6.dominio;

import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;


@Entity
public class Parte {

	//ATRIBUTOS
	
	@Id
	@GeneratedValue
	private long id;
    private float importeArreglo;
    private Date fechaAccidente;
    
    @OneToOne
    @JoinColumn(name="seguro_fk")
    private Seguro seguro;
    //CONSTRUCTORES
    
    public Parte() {}
    
    public Parte(float importeArreglo, Date fechaAccidente,
    		Seguro seguro) {
    	this.importeArreglo = importeArreglo;
    	this.fechaAccidente = fechaAccidente;
    	this.seguro = seguro;
    }
    
    //GETTERS Y SETTERS
    
    public Seguro getSeguro() {
        return seguro;
    }

    public void setSeguro(Seguro seguro) {
        this.seguro = seguro;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public float getImporteArreglo() {
        return importeArreglo;
    }

    public void setImporteArreglo(float importe) {
        this.importeArreglo = importe;
    }

    public Date getFechaAccidente() {
        return fechaAccidente;
    }

    public void setFechaAccidente(Date fechaAccidente) {
        this.fechaAccidente = fechaAccidente;
    }

}
