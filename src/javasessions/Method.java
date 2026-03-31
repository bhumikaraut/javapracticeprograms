package javasessions;

public class Method {

public int Addition(int a, int b) {
	int sum = a+b ;
	return sum;
}

int Subtractiion(int a, int b) {
	int sub=a-b;
	return sub;
}

public int Division(int a, int b) {
	int div= a/b ;
		return div;	
			
}

public double Multiplication(double d, int b) {
	double multi=d*b;
	return multi;
}



public static void main(String[] args) {
	Method m=new Method();
	int addition=m.Addition(3,8);
	System.out.println(addition);
	
	int subtraction=m.Subtractiion(25, 17);
	System.out.println(subtraction);
	
	int division=m.Division(6, 2);
	System.out.println(division);
	
	double multiplication=m.Multiplication(175.5, 5);
	System.out.println(multiplication);
}















}
