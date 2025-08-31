package es.unican.ss;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "SEGUROTODORIESGOFRANQUICIA")
public class SeguroTodoRiesgoFranquicia extends Seguro {

	public SeguroTodoRiesgoFranquicia() {
		super();
	}
	
	public SeguroTodoRiesgoFranquicia(String id, Vehiculo vehiculo){
		super(id, vehiculo);
	}
	
	@Override
	public float getPrecio() {
		float precio = 600;
		
		precio += (getVehiculo().getPotencia() * 1.5);
		
		if(getVehiculo().isUsoProfesional())
			precio += 100;
		
		return precio;
	}
}
