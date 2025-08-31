package es.unican.ss;

import java.util.Date;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlID;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlType;


@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "PARTE")
public class Parte {

	//ATRIBUTOS
	
    @XmlAttribute(name = "id", required = true)
    @XmlID
    private String id;
    @XmlAttribute(name = "importeArreglo", required = true)
    private float importeArreglo;
    @XmlAttribute(name = "fechaAccidente", required = true)
    private Date fechaAccidente;
    @XmlElement(required = true)
    @XmlIDREF
    private Seguro seguro;
    //CONSTRUCTORES
    
    public Parte() {}
    public Parte(String id, float importeArreglo, Date fechaAccidente,
    		Seguro seguro) {
    	this.id = id;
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

    public String getId() {
        return id;
    }

    public void setId(String id) {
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
