public class Student{
	
	String name;
	int age;
	int rollNo;

	public Student(String StudentName, int StudentAge, int StudentRollNo){

	name = StudentName;
	age = StudentAge;
	rollNo = StudentRollNo;

	}

	public void display(){
	System.out.println("Name: " + name);
	System.out.println("Age: " + age);
	System.out.println("Roll No: " + rollNo);

	}

	public static void main(String [] args){

	Student s1 = new Student("Bharat", 25, 64);
	Student s2 = new Student("Viren" , 24, 63);

	s1.display();
	s2.display();
	}
}