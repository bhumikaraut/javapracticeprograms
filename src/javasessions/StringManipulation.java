package javasessions;

public class StringManipulation {
public static void main(String[] args) { 
	//Write a program to check two different strings equality.
	String a= "java";
	String b="JAVA";
	if
	(a.equals(b)) {
		System.out.println("hi");
	}
	else
	{
		System.out.println("bye");
	}
	
	//Remove all  spaces in a String 
		String c ="        Hello      Everyone       ";
	String c1 =c.trim();
	System.out.println(c1);
	String c2=c.replace(" ", "");
	System.out.println(c2);
	
	//print out the last character and first character of a word.
	String d="HelloJava";
	char d1=d.charAt(0);
	char d2=d.charAt(d.length()-1);
	System.out.println(d1);
	System.out.println(d2);
	
	//program to verify a word or a character contained in the sentence.
	if(d.contains("Hello"))
	{System.out.println("hi");}
	else 
	{System.out.println("bye");}
	
	//function/ method to reverse your own name.


	
}

	
	
	
	
	
	
	
	
	
	
	
}
