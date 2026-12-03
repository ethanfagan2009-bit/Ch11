class RobotDriver {
	public static void main(String[] args) {
		Robot r = new Robot("Bolt", 2, 3);
		r.forward(4);
		r.turnRight();
		r.forward(3);
		r.turnRight();
		r.turnRight();
		r.turnRight();
		System.out.println(r);
		r.turnLeft();
		r.forward(10);
		Robot s = new Robot("Volt", 0, 0);
		System.out.println(r);
		System.out.println(r.distanceTo(s));
		System.out.println(r.getDistanceTravelled());


	}
}



//Bolt at (5, 7) facing north
//Bolt at (-5, 7) facing north
//12
//17
