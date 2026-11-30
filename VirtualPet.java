public class VirtualPet {
	private int hunger, happiness;
	private String name;
	
	public VirtualPet(String name){
		this.name=name;
		hunger=5;
		happiness=5;
	}
	public VirtualPet(String name, int hunger, int happiness){
		this.name=name;
		this.hunger=hunger;
		this.happiness=happiness;
	}
	
	public int getHunger() {
		return hunger;
	}
	public int getHappiness() {
		return happiness;
	}
	public String getName() {
		return name;
	}
	
	public void feed() {
		hunger-=3;
		if(hunger<0) hunger=0;
	}
	public void play() {
		hunger+=1;
		if(hunger>10) hunger=10;
		happiness+=2;
		if(happiness>10) happiness=10;
	}
	public boolean isHappy() {
		if(happiness>=7 && hunger<=4) return true;
		return false;
	}
	public String toString() {
		String result = (name + "  " + "Hunger: " + hunger + " " + "Happiness: " + happiness);
		return result;
	}
}
