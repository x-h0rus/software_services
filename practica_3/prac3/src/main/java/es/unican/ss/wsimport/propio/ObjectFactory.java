
package es.unican.ss.wsimport.propio;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the es.unican.ss.wsimport.propio package. 
 * <p>An ObjectFactory allows you to programatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private final static QName _DatosNoDisponibles_QNAME = new QName("http://www.unican.es/ss/SSEstimacionParadasTUS", "DatosNoDisponibles");
    private final static QName _ParadaNoValida_QNAME = new QName("http://www.unican.es/ss/SSEstimacionParadasTUS", "ParadaNoValida");
    private final static QName _GetStop_QNAME = new QName("http://www.unican.es/ss/SSEstimacionParadasTUS", "getStop");
    private final static QName _GetStopId_QNAME = new QName("http://www.unican.es/ss/SSEstimacionParadasTUS", "getStopId");
    private final static QName _GetStopIdResponse_QNAME = new QName("http://www.unican.es/ss/SSEstimacionParadasTUS", "getStopIdResponse");
    private final static QName _GetStopResponse_QNAME = new QName("http://www.unican.es/ss/SSEstimacionParadasTUS", "getStopResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: es.unican.ss.wsimport.propio
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link DatosNoDisponibles }
     * 
     */
    public DatosNoDisponibles createDatosNoDisponibles() {
        return new DatosNoDisponibles();
    }

    /**
     * Create an instance of {@link ParadaNoValida }
     * 
     */
    public ParadaNoValida createParadaNoValida() {
        return new ParadaNoValida();
    }

    /**
     * Create an instance of {@link GetStop }
     * 
     */
    public GetStop createGetStop() {
        return new GetStop();
    }

    /**
     * Create an instance of {@link GetStopId }
     * 
     */
    public GetStopId createGetStopId() {
        return new GetStopId();
    }

    /**
     * Create an instance of {@link GetStopIdResponse }
     * 
     */
    public GetStopIdResponse createGetStopIdResponse() {
        return new GetStopIdResponse();
    }

    /**
     * Create an instance of {@link GetStopResponse }
     * 
     */
    public GetStopResponse createGetStopResponse() {
        return new GetStopResponse();
    }

    /**
     * Create an instance of {@link TimeEstimation }
     * 
     */
    public TimeEstimation createTimeEstimation() {
        return new TimeEstimation();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link DatosNoDisponibles }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link DatosNoDisponibles }{@code >}
     */
    @XmlElementDecl(namespace = "http://www.unican.es/ss/SSEstimacionParadasTUS", name = "DatosNoDisponibles")
    public JAXBElement<DatosNoDisponibles> createDatosNoDisponibles(DatosNoDisponibles value) {
        return new JAXBElement<DatosNoDisponibles>(_DatosNoDisponibles_QNAME, DatosNoDisponibles.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ParadaNoValida }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ParadaNoValida }{@code >}
     */
    @XmlElementDecl(namespace = "http://www.unican.es/ss/SSEstimacionParadasTUS", name = "ParadaNoValida")
    public JAXBElement<ParadaNoValida> createParadaNoValida(ParadaNoValida value) {
        return new JAXBElement<ParadaNoValida>(_ParadaNoValida_QNAME, ParadaNoValida.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetStop }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GetStop }{@code >}
     */
    @XmlElementDecl(namespace = "http://www.unican.es/ss/SSEstimacionParadasTUS", name = "getStop")
    public JAXBElement<GetStop> createGetStop(GetStop value) {
        return new JAXBElement<GetStop>(_GetStop_QNAME, GetStop.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetStopId }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GetStopId }{@code >}
     */
    @XmlElementDecl(namespace = "http://www.unican.es/ss/SSEstimacionParadasTUS", name = "getStopId")
    public JAXBElement<GetStopId> createGetStopId(GetStopId value) {
        return new JAXBElement<GetStopId>(_GetStopId_QNAME, GetStopId.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetStopIdResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GetStopIdResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://www.unican.es/ss/SSEstimacionParadasTUS", name = "getStopIdResponse")
    public JAXBElement<GetStopIdResponse> createGetStopIdResponse(GetStopIdResponse value) {
        return new JAXBElement<GetStopIdResponse>(_GetStopIdResponse_QNAME, GetStopIdResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetStopResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GetStopResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://www.unican.es/ss/SSEstimacionParadasTUS", name = "getStopResponse")
    public JAXBElement<GetStopResponse> createGetStopResponse(GetStopResponse value) {
        return new JAXBElement<GetStopResponse>(_GetStopResponse_QNAME, GetStopResponse.class, null, value);
    }

}
