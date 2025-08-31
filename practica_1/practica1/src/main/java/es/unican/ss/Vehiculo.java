package es.unican.ss;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlType;


@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "VEHICULO")
public class Vehiculo {

    @XmlAttribute(name = "matricula", required = true)
    protected String matricula;
    @XmlAttribute(name = "potencia", required = true)
    protected float potencia;
    @XmlAttribute(name = "usoProfesional", required = true)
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

}
