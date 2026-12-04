class RobotDriver {
	public static void main(String[] args) {
		Robot e = new Robot("clanker", -5, 6);
		moveTo(e, 0, 0);


	}
	public static void B2b() {
		Robot check = new Robot("check", 0, 0);
		Robot clanka = new Robot("Clanka", 0, 0) ;
		for(int i=0; i<4; i++) {
			clanka.forward(5);
			clanka.turnRight();
		}
		if(clanka.sameSpot(check)) System.out.println("yay"); 
	}
	
	public static void B2d() {
		Robot check = new Robot("check", 0, 0);
		Robot clanka = new Robot("Clanka", 0, 0);
		for(int i=0; clanka.distanceTo(check)<20; i++) {
			clanka.forward(i);
			clanka.turnRight();
		}
		System.out.println("X: "+clanka.getX()+" Y: "+clanka.getY()+" DistanceTravel: "+clanka.getDistanceTravelled()); 
	}
	static void moveTo(Robot r, int targetX, int targetY) {
		
		Robot n = new Robot("Clanka", targetX, targetY);
		
		if(targetX<r.getX()) {
			while(!r.getHeading().equals("E")) r.turnRight();
			r.forward(targetX-r.getX());
		} 
		if(targetX>r.getX()) {
			while(!r.getHeading().equals("W")) r.turnRight();
			r.forward(r.getX()-targetX);
		} 
		if(targetY<r.getY()) {
			while(!r.getHeading().equals("S")) {
				r.turnLeft();
				
			}
			r.forward(r.getY()-targetY);
		} 
		if(targetY>r.getY()) {
			while(!r.getHeading().equals("N")) r.turnLeft();
			r.forward(targetY-r.getY());
		} 
		System.out.println(r.sameSpot(n));
		System.out.println("X: "+r.getX()+" Y: "+r.getY()); 
	}
}

	
	



//Bolt at (5, 7) facing north
//Bolt at (-5, 7) facing north
//12
//17
