package javasessions;

public class Assignment1 {

	public static void main(String[] args) {
		m1();
		System.out.println("-----------------");
	m2();
	System.out.println("-----------------");
	m3();
	System.out.println("-----------------");
	m4();
	System.out.println("-----------------");
	m5();
	System.out.println("-----------------");
	m6();
	System.out.println("-----------------");
	m7();
	System.out.println("-----------------");
	m8();
	System.out.println("-----------------");
	m9();
	
	}
				
		
public static void m1() {
		String name = "Bhumika";
		String surname = "Raut";
        String Fullname = name + " " + surname;

		System.out.println(Fullname);
		}

public static void m2() {
	int a=74;
	int b=36;
	int sum=a+b;
	System.out.println(sum);
}

public static void m3() {
	int a=50;
	int b=3;
	int result=a/b;
	System.out.println(result);
}

//((25.5 * 3.5 - 3.5 * 3.5) / (40.5 - 4.5)) 

//Expected Output 2.138888888888889

public static void m4() {
	float a=25.5f;
	float b=3.5f;
	float c=40.5f;
	float d=4.5f;
	float R1=(a*b-b*b);
	float R2=(c-d);
	double result=(R1/R2);
	System.out.println(result);
}

public static void m5() {
	String s="Hello Selenium ";
	char c='t';
	System.out.println(s+c);
	
}
//100, 200, 3400. Add them and concatenate and generate this output String : 

//"Your Total  amount is. 3700".
public static void m6() {
	int a=100;
	int b=200;
	int c=3400;
	System.out.println("Your Total  amount is." + (a+b+c));
		
}
//Print the ASCII value of the character 'h'.
public static void m7() {
	char c='h';
	System.out.println((int)c);
	
}
//Write a program to add 3 to the ASCII value of the character 'd' and print the equivalent character.

public static void m8() {
	char c='d';
	System.out.println((int)c + 3);
		
}
//Write a program to find the square of the number 3.9.

public static void m9() {
	double a=3.9;
	System.out.println(Math.sqrt(a));
}
	
}
