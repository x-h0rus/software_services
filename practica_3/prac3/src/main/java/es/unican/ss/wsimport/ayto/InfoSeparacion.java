
package es.unican.ss.wsimport.ayto;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para InfoSeparacion complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="InfoSeparacion"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="tiempo" type="{http://www.w3.org/2001/XMLSchema}short"/&gt;
 *         &lt;element name="espacio" type="{http://www.w3.org/2001/XMLSchema}short"/&gt;
 *         &lt;element name="estado" type="{http://www.w3.org/2001/XMLSchema}unsignedByte"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "InfoSeparacion", propOrder = {
    "tiempo",
    "espacio",
    "estado"
})
public class InfoSeparacion {

    protected short tiempo;
    protected short espacio;
    @XmlSchemaType(name = "unsignedByte")
    protected short estado;

    /**
     * Obtiene el valor de la propiedad tiempo.
     * 
     */
    public short getTiempo() {
        return tiempo;
    }

    /**
     * Define el valor de la propiedad tiempo.
     * 
     */
    public void setTiempo(short value) {
        this.tiempo = value;
    }

    /**
     * Obtiene el valor de la propiedad espacio.
     * 
     */
    public short getEspacio() {
        return espacio;
    }

    /**
     * Define el valor de la propiedad espacio.
     * 
     */
    public void setEspacio(short value) {
        this.espacio = value;
    }

    /**
     * Obtiene el valor de la propiedad estado.
     * 
     */
    public short getEstado() {
        return estado;
    }

    /**
     * Define el valor de la propiedad estado.
     * 
     */
    public void setEstado(short value) {
        this.estado = value;
    }

}
