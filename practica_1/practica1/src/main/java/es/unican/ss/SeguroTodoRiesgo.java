package es.unican.ss;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "SEGUROTODORIESGO")
public class SeguroTodoRiesgo extends Seguro {
	
	public SeguroTodoRiesgo() {
		super();
	}
	
	public SeguroTodoRiesgo(String id, Vehiculo vehiculo){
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
