// Assessment 1

// public class Main {
// 	static String personName = "Shiva";
// 	static int age = 20;
// 	static String city = "Thiruvanamalai";
// 	static String profession = "Hotel Manager";
// 		public static void displayValues(){
// 			System.out.println("Person Name:"+ personName);
// 			System.out.println("Age:" + age);
// 			System.out.println("City:" + city);
// 			System.out.println("Profession" + profession );
// 		}
// 			public static void main(String[] args){
// 				displayValues();
// 			}
// }

// Assessment 2

// public class Main {
// 	String studentName = "Kaviya Maran";
// 		int rollNumber = 200343;
// 		String className = "B.Sc computer science";
// 		int maths = 54;
// 		int computerScience = 59;
// 		int physics = 58;
		
// 		int calculateMark(){
// 			int total = maths+computerScience+physics ;
// 			return total;
// 		}
		
// 		void displayDetails(){
// 			int totalMarks = calculateMark();
// 			System.out.println("-------Student Report---------");
// 			System.out.println("Student Name:"+studentName);
// 			System.out.println("Roll Number:"+ rollNumber);
// 			System.out.println("Class Name:" + className);
// 			System.out.println("Maths:" + maths);
// 			System.out.println("Computer Science:" + computerScience);
// 			System.out.println("physics:" + physics);
// 			System.out.println("Total Marks:"+ totalMarks);
// 		}
		
	
// 	public static void main(String[] args){
// 		Main obj = new Main();
// 		obj.displayDetails();
// 	}
// }


// Assessment 3

// import java.util.Scanner;

// class personDetails {
// 	private String name;
	
// 	public void setName(String name){
// 		this.name = name;
// 	}
// 	public String getName(){
// 	return name;
// 	}
// 	int age;
// 	String city;
// 	int experience;
// 	String specialization;
// 	String achievements;
// 	int salary;
	
	
// }

// class Cricketer extends personDetails {	
// }
// class Student extends personDetails {
// }
// public class Main {
// 	public static void main(String[] args){
// 		Cricketer cricket = new Cricketer();
// 		Scanner input = new Scanner(System.in);
// 		System.out.print("Cricketer Name: ");
// 		cricket.setName(input.nextLine());
// 		System.out.print("Cricketer Age: ");
// 		cricket.age = input.nextInt();
// 		input.nextLine();
// 		System.out.print("Cricketer City: ");
// 		cricket.city = input.nextLine();
// 		System.out.print("Cricketer Experince: ");
// 		cricket.experience = input.nextInt();
// 		input.nextLine();
// 		System.out.print("Cricketer Specialization: ");
// 		cricket.specialization = input.nextLine();
// 		System.out.print("Cricketer Achievements: ");
// 		cricket.achievements = input.nextLine();
// 		System.out.print("Cricketer Salary: ");
// 		cricket.salary = input.nextInt();
// 		input.nextLine();
		
// 		Student stu = new Student();
// 		System.out.print("Student Name: ");
// 		stu.setName(input.nextLine());
// 		System.out.print("Student Age: ");
// 		stu.age = input.nextInt();
// 		input.nextLine();
// 		System.out.print("Student City: ");
// 		stu.city = input.nextLine();
// 		System.out.print("Student Achievements: ");
// 		stu.achievements = input.nextLine();
// 		input.nextLine();
		
		
		
// 		System.out.println("----------Cricketer Details-----------");
// 		System.out.println("Cricketer Name: " + cricket.getName());
// 		System.out.println("Cricketer Age: " + cricket.age);
// 		System.out.println("Cricketer City: " + cricket.city);
// 		System.out.println("Cricketer Experince: " + cricket.experience);
// 		System.out.println("Cricketer Specialization: " + cricket.specialization);
// 		System.out.println("Cricketer Achievements: " + cricket.achievements);
// 		System.out.println("Cricketer Salary: " + cricket.salary);
		
		
// 		System.out.println("----------Student Details-----------");
// 		System.out.println("Student Name: " + stu.getName());
// 		System.out.println("Student Age: " + stu.age);
// 		System.out.println("Student City: " + stu.city);
// 		System.out.println("Student Achievements: " + stu.achievements);
// 	}
// }



		
