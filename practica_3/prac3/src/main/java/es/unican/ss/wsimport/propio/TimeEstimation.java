
package es.unican.ss.wsimport.propio;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para timeEstimation complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="timeEstimation"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="min1" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
 *         &lt;element name="min2" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
 *         &lt;element name="route" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "timeEstimation", propOrder = {
    "min1",
    "min2",
    "route"
})
public class TimeEstimation {

    protected int min1;
    protected int min2;
    protected String route;

    /**
     * Obtiene el valor de la propiedad min1.
     * 
     */
    public int getMin1() {
        return min1;
    }

    /**
     * Define el valor de la propiedad min1.
     * 
     */
    public void setMin1(int value) {
        this.min1 = value;
    }

    /**
     * Obtiene el valor de la propiedad min2.
     * 
     */
    public int getMin2() {
        return min2;
    }

    /**
     * Define el valor de la propiedad min2.
     * 
     */
    public void setMin2(int value) {
        this.min2 = value;
    }

    /**
     * Obtiene el valor de la propiedad route.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRoute() {
        return route;
    }

    /**
     * Define el valor de la propiedad route.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRoute(String value) {
        this.route = value;
    }

}
