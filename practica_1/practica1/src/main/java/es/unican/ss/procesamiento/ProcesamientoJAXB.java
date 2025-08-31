package es.unican.ss.procesamiento;

import java.io.File;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;

import es.unican.ss.Cliente;
import es.unican.ss.Empresa;
import es.unican.ss.Seguro;
import es.unican.ss.SeguroTerceros;
import es.unican.ss.SeguroTodoRiesgo;
import es.unican.ss.Vehiculo;

public class ProcesamientoJAXB {

	public static void main(String[] args) {
		
		//creamos el JAXBContext
		JAXBContext jaxbctx;

		try {
			jaxbctx = JAXBContext.newInstance(Empresa.class);
			
			// Procesamos el documento (Unmarshall)
			Unmarshaller unmarshaller = jaxbctx.createUnmarshaller();
			Empresa empresa = (Empresa) unmarshaller.unmarshal(
					new File("src/main/resources/XML_p1.xml"));
			
			//Comprobamos que muestra correctamente el XML
			System.out.println(empresa);
		
			//Introducimos un nuevo cliente
			Cliente c = new Cliente("c4", "Adrian", "44444444D", "adri@gmail.com");
			
			//Creamos los dos seguros
			Seguro s1 = new SeguroTerceros("s5", new Vehiculo("5555G", 100, false));
			Seguro s2 = new SeguroTodoRiesgo("s7", new Vehiculo("7777H", (float)138.5, true));
			
			//Anhdimos los seguros al cliente
			c.getSeguro().add(s1);
			c.getSeguro().add(s2);
			
			//Anhadimos el cliene a la empresa
			empresa.getClientes().add(c);
			
			//Volcamos a un nuevo fichero xml
			Marshaller marshaller = jaxbctx.createMarshaller();
			marshaller.marshal(empresa, new File("src/main/resources/XML_ej5.xml"));
			
			//Comprobamos que se ha hecho bien
			empresa = (Empresa) unmarshaller.unmarshal(
					new File("src/main/resources/xml_ej5.xml"));
			
			System.out.println(empresa);

		} catch (JAXBException e) {
			System.out.println("Ha entrado al putisimo catch");
			e.printStackTrace();
		}
	}
}
