package es.unican.ss.IT;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Before;
import org.junit.Test;


import es.unican.ss.bus.TimeEstimation;
import es.unican.ss.bus.ISSEstimacionParadasTUS;
import es.unican.ss.bus.SSEstimacionParadasTUS;
import es.unican.ss.exceptions.DatosNoDisponibles;
import es.unican.ss.exceptions.ParadaNoValida;

public class SSEstimacionParadasTUSIT {

	private ISSEstimacionParadasTUS sut;

	@Before
	public void setUp() {
		sut = new SSEstimacionParadasTUS();
	}

	@Test
	public void getStopIdTest() {
		//Caso valido (no se porque saca una lista vacia)

		try {
			String stopId = sut.getStopId("AVENIDA VICENTE TRUEBA 8", "61");
			assertEquals(stopId, "61-12-23-1-440-14783");
		} catch (Exception e) {
			fail();
		}

		//Caso no valido

		try {
			String numStop = sut.getStopId("AVENIDA VICENTE TRUEBA 8", "90");
			assertEquals(null, numStop);
		} catch (Exception e) {
			fail();
		} 

		try {
			String numStop = sut.getStopId("CAMILO ALONSO VEGA 521", "51");
			assertEquals(null, numStop);
		} catch (Exception e) {
			fail();
		}
	}

	@Test
	public void getStopTest() {

		//Caso valido
		try {
			TimeEstimation te = sut.getStop("AVENIDA VICENTE TRUEBA 8", "61");
			assertEquals(te.getRoute(), 190);
		} catch (ParadaNoValida e) {
			fail();
		} catch (DatosNoDisponibles e) {
			//fail();
		}
		
		//Caso no valido (ParadaNoValida)
		try {
			TimeEstimation te = sut.getStop("AVENIDA VICENTE TRUEBA 8", "90");
			assertEquals(te.getRoute(), 190);
			fail();
		} catch (ParadaNoValida e) {
			
		} catch (DatosNoDisponibles e) {
			fail();
		}
	}

}
