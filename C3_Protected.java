package accessModifiers;

public class C3_Protected extends B{
	{
		C3_Protected obj = new C3_Protected();
		int output = obj.z;
		System.out.println("Value of Z:" + output);
		obj.ProtectedMethod();
	}

}
