package javasessions;

public class PrintAscii {
	// Print A-Z , a-z, 0-9 with  
	//the respective ASCII numbers the console one using while and for loop.
	public static void m1() {
		/*char c='A';
		while(c <= 'Z');
		int Ascii=(int)c;
		System.out.println((c + Ascii));
		c++;*/
		
		for (char ch = 'A'; ch <= 'Z'; ch++) {
           int asciiValue = (int) ch; // Casting the char to an int
           System.out.println("The ASCII value of '" + ch + "' is: " + asciiValue);
        }
		for(char i='0'; i<= '9'; i++) {
		
			System.out.println((int)i);
		}
		
		for(char c='a'; c<='z'; c++) {
			System.out.println((int)c);
		}
		
		
	}
	 
	public static void m2() {
		for(float i=1.0f; i<=10.0 ; i++) {
			System.out.println(i);
		} 
	}
	public static void m3() {
		for(int i=0; i<=99 ; i++) {
			if(i%9==0) {
				System.out.println(i);
		} 
	}
	}
	public static void main(String[] args) {
	
PrintAscii.m3();
	}

}
