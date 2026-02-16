package OOP_Problems;

final class Student{
	private int id;
	private final String name;
	public Student(int id , String name) {
		this.id = id;
		this.name = name;
	}
	
	public int getId() {
		return id;
	}
	
	public String getName() {
		return name;
	}
}

public class Immutable_class_implementation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s1 = new Student(101 , "Sarthak");
		Student s2 = new Student(102 , "Kedar");
		
		
		System.out.println("Id : " +s1.getId());
		System.out.println("Name :" +s1.getName());

	}

}
