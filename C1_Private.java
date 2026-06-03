package accessModifiers;
class A{
	int x = 100;
	void Astha() {
		System.out.println("Shut Up SOUVIK");
	}
}

public class C1_Private {

	public static void main(String[] args) {
		A obj = new A();
		int output = obj.x;
		System.out.println("The output is:" + output);

	}

}
