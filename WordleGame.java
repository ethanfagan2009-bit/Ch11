public class WordleGame {
	private int guesses = 6;
	private boolean solved= false;
	private String secret;
	public WordleGame(String secret) {
		this.secret=secret;
	}
	
	public int getGuessesLeft() {
		return guesses;
	}
	public boolean isSolved() {
		return solved;
	}
	public boolean isOver() {
		if(guesses<=0 || solved) return true;
		return false;
	}
	public String guess(String guess) {
		if(!isOver()) {
			String result= "";
			for(int i=0; i<5;i++) {
				boolean right=false;
				if(guess.substring(i, i+1).equals(secret.substring(i, i+1))) {
					result+="G";
					right=true;
				}
				if(secret.indexOf(guess.substring(i, i+1))==-1 && !right) {
					result+="-";
				}
				if(secret.indexOf(guess.substring(i, i+1))>=0 && !right) {
					result+="Y";
				}
			}
			if(result.equals("GGGGG")) solved=true;
			isOver();
			guesses--;
			return result;
		} else {
			return "GAMEOVER";
		}
		
	}
}
