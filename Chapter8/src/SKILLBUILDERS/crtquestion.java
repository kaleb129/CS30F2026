package SKILLBUILDERS;

public class crtquestion { interface Wo {
	public int doThat();
}
public class Bo{
	private int x;
	public Bo(int z) {
		x = z;
	}
	public int doThis() {
		return(2);
				
	}
	public int doNow() {
		return(15);
	}
}
}

public class Roo extends Bo implements Wo {
	public Roo {
		super(1);
		
	}
	public int doThis() {
		return(10);
				
	}
	private int doThat() {
		return(20);
	}
}