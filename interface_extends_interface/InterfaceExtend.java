 

interface car{
	void engine();
}

interface bike extends car{
	void interior();
}

class Automobiles implements bike{
	
	public void engine() {
		System.out.println("The Engine is too good ....");
	}
	public void interior() {
		System.out.println("Interior is So Good..");
	}
}

public class InterfaceExtend{

	public static void main(String[] args) {
		Automobiles obj = new Automobiles();
		
		obj.engine();
		obj.interior();

	}

}
