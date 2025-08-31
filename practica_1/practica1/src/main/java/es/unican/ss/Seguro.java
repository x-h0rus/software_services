package es.unican.ss;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlID;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;


@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "SEGURO")
@XmlSeeAlso({
    SeguroTerceros.class,
    SeguroTodoRiesgo.class,
    SeguroTodoRiesgoFranquicia.class
})
public abstract class Seguro {

	//ATRIBUTOS
    
    @XmlAttribute(name = "identificador", required = true)
    @XmlID
    protected String identificador;
    @XmlAttribute(name = "precio", required = true)
    protected float precio;
    @XmlElement(name = "VEHICULO", required = true)
    protected Vehiculo vehiculo;
    
    //CONSTRUCTORES
    public Seguro() {}
    public Seguro(String id, Vehiculo vehiculo){
    	this.identificador = id;
    	this.vehiculo = vehiculo;
    }
    	
    //GETTERS Y SETTERS

    public String getIdentificador() {
        return identificador;
    }

    public void setIdentificador(String id) {
        this.identificador = id;
    }

    public abstract float getPrecio();

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }
}
