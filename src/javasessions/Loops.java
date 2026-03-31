package javasessions;

public class Loops {
public static void main(String[] args) {
	Loops.m6();
}

public static void m1() {
	for(int i=0; i<5; i++) {
		System.out.println("I am Batman");
	}

   for(int i=1;i<= 9;i++) {
	System.out.println("I am Batman " + i);
   }
}
 
//WAP to print 10 to 1 using for, while and do-while loop
  public static void m2() {
	  int i=10;
	while(i<= 10 && i>=1) {
		System.out.println(i);
		i--;
	}  
  }
  public static void m3() {
	  int i=10;
	  do {System.out.println(i); 
	  i--;}
	  while(i<= 10 && i>=1) ; 
  }
  
  //print "Hello World" ten times using while loop
  public static void m4() {
	 int i=1;
	 while(i<=10) {
		 System.out.println("Hello World");
		 i++;
	 }
	  }
 //print all the multiplication of 5 from 1 to 100 
  public static void m5() {
	   { int i=1;
	   do {
		  if (i%5==0) {
		  System.out.println(i);}  
		  i++;}
		   while(i<=100);
	  }
	   
	   for(int i=1; i<=100; i++) {
		   if (i%5==0) {
				  System.out.println(i);} 
	   }
		  	  
  }
 // Print all odd and even numbers between 1 to 100
  public static void m6() {
	  for(int i=1; i<=100; i++) {
		  if(i%2==0) {
			 System.out.println(i + " is even number") ;}
	     else 
			 {System.out.println(i + " is odd number"); }
		  
	  }
  }
  
}
