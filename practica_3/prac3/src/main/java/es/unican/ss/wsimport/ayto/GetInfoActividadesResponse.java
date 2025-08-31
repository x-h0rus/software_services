
package es.unican.ss.wsimport.ayto;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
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
 *         &lt;element name="GetInfoActividadesResult" type="{http://tempuri.org/}ArrayOfActividadesInfo" minOccurs="0"/&gt;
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
    "getInfoActividadesResult"
})
@XmlRootElement(name = "GetInfoActividadesResponse")
public class GetInfoActividadesResponse {

    @XmlElement(name = "GetInfoActividadesResult")
    protected ArrayOfActividadesInfo getInfoActividadesResult;

    /**
     * Obtiene el valor de la propiedad getInfoActividadesResult.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfActividadesInfo }
     *     
     */
    public ArrayOfActividadesInfo getGetInfoActividadesResult() {
        return getInfoActividadesResult;
    }

    /**
     * Define el valor de la propiedad getInfoActividadesResult.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfActividadesInfo }
     *     
     */
    public void setGetInfoActividadesResult(ArrayOfActividadesInfo value) {
        this.getInfoActividadesResult = value;
    }

}
