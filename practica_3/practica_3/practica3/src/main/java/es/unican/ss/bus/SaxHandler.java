package es.unican.ss.bus;



import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;


public class SaxHandler extends DefaultHandler{

	//Atributos
	private String nameStopSearched;
	private String lineSearched;
	private String identifier;
	private String nameStop;
	private String numStop;
	private String line;


	//Atributos auxiliares para el parseo
	private boolean isIdentifier;
	private boolean isNameStop;
	private boolean isNumStop;
	private boolean isLine;

	//Atributo para el metodo characters
	private String text = null;

	//Mapa con las paradas
	private BusStop busStop;


	//Constructor
	public SaxHandler(String nameStop, String line) {
		this.nameStopSearched = nameStop;
		this.lineSearched = line;
		this.busStop = null;
		isIdentifier = false;
		isNameStop = false;
		isNumStop = false;
		isLine = false;
	}

	@Override
	public void startDocument() throws SAXException {
		System.out.println("Parsing...");
	}

	@Override
	public void startElement(String uri, String localName, String qName, Attributes attributes) {
		//Comprobamos que el campo es el de identificador
		if (qName.equals("str") && attributes.getValue("name").equals("dc:identifier")) {
			isIdentifier = true;
		}
		//Comprobamos que el campo es el de nombre de la parada
		if (qName.equals("str") && attributes.getValue("name").equals("ayto:NombreParada")) {
			isNameStop = true;
		}
		//Comprobamos que el campo es el de numero de la parada
		if(qName.equals("str") && attributes.getValue("name").equals("ayto:NParada")) {
			isNumStop = true;
		}
		//Comprobamos que el campo es el de linea de la parada
		if(qName.equals("str") && attributes.getValue("name").equals("ayto:Linea")) {
			isLine = true;
		}
	}


	@Override
	public void endElement(String uri, String localName, String qName) {
		//Obtenemos el identificador de la parada
		if (qName.equals("str") && isIdentifier) {
			identifier = text;
			isIdentifier = false;
		}
		//Obtenemos el nombre de la parada
		if (qName.equals("str") && isNameStop) {
			nameStop = text;
			isNameStop = false;
		}
		//Obtenemos el numero de la parada
		if (qName.equals("str") && isNumStop) {
			numStop = text;
			isNumStop = false;
		}
		//Obtenemos la linea
		if (qName.equals("str") && isLine) {
			line = text;
			isLine = false;
		}

		//Aqui ha acabado el recurso, y comprobamos si los datos obtenidos son correctos
		if (qName.equals("resource")) {
			if (nameStop.equals(nameStopSearched) && line.equals(lineSearched)) {
				System.out.println(nameStop);
				System.out.println(line);
				System.out.println(identifier);

				busStop = new BusStop(identifier, numStop, line, nameStop);
			}
		}

	}

	@Override
	public void characters(char[] ch, int start, int length) throws SAXException {
		text = new String(ch, start, length).trim(); 
	}

	@Override
	public void endDocument() throws SAXException {

		System.out.println("Ending...");
	}

	public BusStop getBusStop(){
		return busStop;
	}

	public void BusStop(BusStop busStop) {
		this.busStop = busStop;
	}
}
