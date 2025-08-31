package es.unican.ss.bus;

public class TimeEstimation {
	
	private String route;
	private int min1;
	private int min2;
	
	
	public TimeEstimation() {
	}
	
	public TimeEstimation(String route, int min1, int min2) {
		this.route = route;
		this.min1 = min1;
		this.min2 = min2;
	}

	//GETTERS
	
	public String getRoute() {
		return route;
	}

	public int getMin1() {
		return min1;
	}

	public int getMin2() {
		return min2;
	}

	//SETTERS
	
	public void setRoute(String route) {
		this.route = route;
	}

	public void setMin1(int min1) {
		this.min1 = min1;
	}

	public void setMin2(int min2) {
		this.min2 = min2;
	}
	
	
}
