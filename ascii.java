package January28;

public class ascii {
	public void week(char a) {
		switch(a) {
		case 65:
			System.out.println("Marks are scored between 76-100");
			break;
			
		case 66:
			System.out.println("Marks are scored between 51-75");
			break;
		
		case 67:
			System.out.println("Marks are scored between 35-50");
		    break;
		default:
			System.out.println("Invalid Marks");
			
			
		}
		
	}
	
	
	public static void main(String[] args) {
		ascii a = new ascii();
		a.week('A');
		
	}

}
