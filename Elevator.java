public class Elevator {
	private int topFloor, floorsTraveled, floor;
	
	public Elevator(int topFloor) {
		this.topFloor=topFloor;
		floor=1;
		floorsTraveled=0;
	}
	
	public int getCurrentFloor() {
		return floor;
	}
	
	public int getFloorsTravelled() {
		return floorsTraveled;
	}
	
	public int getTop() {
		return topFloor;
	}
	
	public boolean goTo(int go) {
		if(go < topFloor && go!=floor && go>=1) {
			floorsTraveled+=Math.abs(go-floor);
			floor=go;
			return true;
		}
		return false;
	}
	
	public String toString() {
		String result=("Floor: " + floor + " of " + topFloor);
		return result;
	}

}
