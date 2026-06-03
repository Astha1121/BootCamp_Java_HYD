package decisionMakingStatements;

public class Nested_If {

	public static void main(String[] args) {
		String address = "Panji";
		
		if (address.endsWith("India")) {
			if (address.contains("Begusarai")) {
				System.out.println("Your City is Begusarai");
			}
			else if (address.contains("Patna")){
				System.out.println("Your City is Patna");
			}
			else {
				System.out.println("Your City is not in India");
			}
		}
		else {
			System.out.println("Not living in India");
		}

	}

}
