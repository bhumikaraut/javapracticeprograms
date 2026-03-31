package javasessions;

public class Person {
	//name (String), age (int), and gender (String)
private String name;
private int age;
private String gender;

public void setName(String name) {
	this.name=name;
	
}

public String getName() {
	return name;
}

public int getAge() {
	return age;
}

public void setAge(int age) {
	this.age = age;
}

public void setGender(String gender) {
	this.gender=gender;
}

public String getGender() {
	return gender;
}

public void printInfo() {
	System.out.println(name + age + gender);
}



}
