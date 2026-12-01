public class Hero {
	private int maxHp, power, hp;
	private static int heroCount;
	private String name;
	
	public Hero(String name, int maxHp, int power) {
		heroCount++;
		this.maxHp=maxHp;
		this.name=name;
		this.power=power;
		hp=maxHp;
	}
	public int getMaxHp() {
		return maxHp;
	}
	public int getHp() {
		return hp;
	}
	public String getName() {
		return name;
	}
	public int getPower() {
		return power;
	}
	static int getHeroCount() {
		return heroCount;
	}
	
	public boolean isDefeated() {
		if(hp<=0) return true;
		return false;
	}
	public void takeDamage(int amount) {
		hp-=amount;
		if(hp<0) hp=0;
	}
	public void heal(int amount) {
		if(hp>0)hp+=amount;
		if(hp>maxHp) hp=maxHp;
	}
	public boolean attack(Hero target) {
		if(!isDefeated() && !target.isDefeated() && target.name!=name) {
			target.hp-=power;
			return true;
		}
		return false;
	}
	public String toString() {
		String result="";
		if(isDefeated()) result= (name + " [DEFEATED]");
		if(!isDefeated()) {
			result=(name + " " + "[HP: " + hp + "/" + maxHp + "]");
		}
		return result;
	}

}
