public class Duration {
	private int hours, minutes, seconds;
	public Duration(int hours, int minutes, int seconds) {
		this.hours=hours;
		this.seconds=seconds;
		this.minutes=minutes;
		round();
		
	}
	
	public Duration(int totalSeconds) {
		hours=totalSeconds/3600;
		totalSeconds-=(hours*3600);
		minutes=totalSeconds/60;
		seconds=totalSeconds%60;
	}
	
	public int getHours() {
		return hours;
	}
	public int getMin() {
		return minutes;
	}
	public int getSec() {
		return seconds;
	}
	public int getTotalSeconds() {
		int total=0;
		total+=hours*3600;
		total+=minutes*60;
		total+=seconds;
		return total;
	}
	public void round() {
		if(seconds>=60) {
			int amount=seconds/60;
			seconds-=(60*amount);
			minutes+=amount;
		}
		if(minutes>=60) {
			int amount=minutes/60;
			minutes-=(60*amount);
			hours+=amount;
		}
	}
	
	public Duration add(Duration other) {
		int s=0;
		int m=0;
		int h=0;
		m=minutes+other.minutes;
		s=seconds+other.seconds;
		h=hours+other.hours;
		Duration result = new Duration(h,m,s);
		result.round();
		return result;
	}
	public void increment(int secs) {
		seconds+=secs;
		round();
	}
	public boolean equals(Duration other) {
		if(seconds==other.seconds && minutes==other.minutes && hours==other.hours) return true;
		return false;
	}
	
	public String toString() {
		return String.format("%d:%02d:%02d%n", hours,minutes,seconds);
	}

}
