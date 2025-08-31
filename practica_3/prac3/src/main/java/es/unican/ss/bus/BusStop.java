package es.unican.ss.bus;

public class BusStop {
	
	private String identifier;
	private String numStop;
	private String line;
	private String name;
	
	public BusStop(String identifier, String numStop,
			String line, String name) {
		this.identifier = identifier;
		this.numStop = numStop;
		this.line = line;
		this.name = name;
	}

	//GETTERS
	
	public String getIdentifier() {
		return identifier;
	}

	public String getNumStop() {
		return numStop;
	}

	public String getLine() {
		return line;
	}

	public String getName() {
		return name;
	}

	//SETTERS
	
	public void setIdentifier(String identifier) {
		this.identifier = identifier;
	}

	public void setNumStop(String numStop) {
		this.numStop = numStop;
	}

	public void setLine(String line) {
		this.line = line;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	
}
