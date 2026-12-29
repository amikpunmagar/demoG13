package week6;

public class Main {
	public static void main(String[]args) {
		Main m = new Main();
		m.studentInfo();
		
	}
	public void studentInfo() {
		Student s = new Student();
		
		System.out.println("Then name is "+s.name);
		System.out.println("Then age is "+s.age);
		System.out.println("Then module is "+s.module);
	}
	
}

