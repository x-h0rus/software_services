package es.unican.ss;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "SEGUROTERCEROS")
public class SeguroTerceros extends Seguro {

	//CPNSTRUCTORES
	
	public SeguroTerceros() {
		super();
	}
	
	public SeguroTerceros(String id, Vehiculo vehiculo){
		super(id, vehiculo);
	}

	@Override
	public float getPrecio() {
		float precio = 200;

		precio += (getVehiculo().getPotencia() * 1.5);

		return precio;
	}
}
