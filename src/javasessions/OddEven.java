package javasessions;

public class OddEven {
 //find out whether a given number is even or odd - return true/false.
	public boolean isEven(int a) {
		if (a%2==0)
			{  System.out.println("number is even");      
		return true ;}
		else
		{   System.out.println("number is odd ");     
		return false;} 
	}
	
	
	public static void main(String[] args) {
		OddEven o1=new OddEven();
		o1.isEven(45);
	}
	
	
	
	
	
	
}
