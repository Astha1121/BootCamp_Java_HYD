package jump_ControlStatements;

public class Continue_Statement {

	public static void main(String[] args) {
		for (int i = 0; i <=2 ; i++) {
			for (int j = 0; j <=5 ; j++) {
				if (j == 2) {
					continue;
				}
				System.out.println(j);
			}
		}

	}

}
