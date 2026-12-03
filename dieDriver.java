public class dieDriver {
	public static void main(String[] args) {
		//System.out.println(B1a() + "%");
		//System.out.println(B1b());
		System.out.println("D20: " +twenty() + "%");
		System.out.println("2D6: " + six() + "%");
	}
	// D20 is more likly to roll 15 or more than 2d6 is to roll 9 or more
	public static double B1a() {
		double sevens=0;
		
		for(int i=0; i<1000; i++) {
			Die d1 = new Die();
			Die d2 = new Die();
			if(d1.getValue()+d2.getValue()==7) sevens++;
		}
		return (sevens/1000)*100;
	}
	
	public static int B1b() {
		boolean yatzee=false;
		int count=0;
		while(!yatzee) {
			Die d1 = new Die();
			Die d2 = new Die();
			Die d3 = new Die();
			Die d4 = new Die();
			Die d5 = new Die();
			if(d1.matches(d2) && d1.matches(d3) && d1.matches(d4) && d1.matches(d5)) {
				yatzee=true;
			} else count++;
		}
		return count;
	}
	
	//public static double B1c() {
		
	//}
	public static double twenty() {
		double twenty=0;
		for(int i=0; i<10000; i++) {
			Die d20 = new Die(20);
			if(d20.getValue()>=15) twenty++;
		}
		return (twenty/10000)*100;
	}
	public static double six() {
		double sixs=0;
		for(int i=0; i<10000; i++) {
			Die d1 = new Die();
			Die d2 = new Die();
			if(d1.getValue()+d2.getValue()>=9) sixs++;
		}
		return (sixs/10000)*100;
	}
}
