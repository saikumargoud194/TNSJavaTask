 

final class Company{
	final String companyName="Apple";
	
	String compName;
	
	Company(String name){
		compName=name;
		System.out.println("Updated Company Name: "+compName);
	}
	
	public final void show() {
		System.out.println("Default company Name: "+companyName);
	}
	
}

public class Final {

	public static void main(String[] args) {
		
		Company obj =new Company("ZOHO");
		obj.show();
	}

}
