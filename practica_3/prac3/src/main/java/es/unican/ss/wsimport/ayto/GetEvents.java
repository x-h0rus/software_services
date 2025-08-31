
package es.unican.ss.wsimport.ayto;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para anonymous complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="linea" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="sec" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
 *         &lt;element name="parada" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "linea",
    "sec",
    "parada"
})
@XmlRootElement(name = "GetEvents")
public class GetEvents {

    protected String linea;
    protected int sec;
    protected int parada;

    /**
     * Obtiene el valor de la propiedad linea.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLinea() {
        return linea;
    }

    /**
     * Define el valor de la propiedad linea.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLinea(String value) {
        this.linea = value;
    }

    /**
     * Obtiene el valor de la propiedad sec.
     * 
     */
    public int getSec() {
        return sec;
    }

    /**
     * Define el valor de la propiedad sec.
     * 
     */
    public void setSec(int value) {
        this.sec = value;
    }

    /**
     * Obtiene el valor de la propiedad parada.
     * 
     */
    public int getParada() {
        return parada;
    }

    /**
     * Define el valor de la propiedad parada.
     * 
     */
    public void setParada(int value) {
        this.parada = value;
    }

}
