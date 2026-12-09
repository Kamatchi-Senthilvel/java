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

/// ------------------------------- Basic Calculator --------------------------------


/*import java.util.Scanner;

class Numb {
	int a;
	int b;
	String method;
}

class Addition extends Numb {
	int calculate(int a, int b){
		return a + b ;
	}
}

class Subtraction extends Numb {
	int subCalculate(int a, int b){
		return a-b ;
	}
}

class Multiple extends Numb {
	int multiCalculate(int a, int b){
		return a*b;
	}
}

class Division extends Numb {
	int divisionCal(int a , int b){
		return a/b;
	}
}

public class Main{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		Numb num = new Numb();
		System.out.print("Enter A:");
		num.a = sc.nextInt();
		sc.nextLine();
		System.out.print("Enter B:");
		num.b = sc.nextInt();
		sc.nextLine();
		System.out.print("Enter Method:");
		num.method = sc.nextLine();
		
		Addition add = new Addition();
		Subtraction sub = new Subtraction();
		Multiple mul = new Multiple();
		Division divi = new Division();
		
		switch(num.method){
			case "Add":
			System.out.println(add.calculate(num.a,num.b));
			break;
			case "Sub":
			System.out.println(sub.subCalculate(num.a,num.b));
			break;
			case "Multi":
			System.out.println(mul.multiCalculate(num.a,num.b));
			break;
			case "div":
			System.out.println(divi.divisionCal(num.a,num.b));
			break;
			default:
			System.out.println("Invalid choice");
		}
	}
}

*/		

// Basic Calculator

/*import java.util.Scanner;

class Calculator {

	double addition(double a , double b){
		return a + b ;
	}
	
	double subtraction(double a, double b){
		return a - b ;
	}
	
	double multiple(double a , double b){
		return a * b ;
	}
	
	double division (double a, double b){
		return a/b;
	}
	
}

public class Main {
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		Calculator calci = new Calculator();
		System.out.print("Enter first number: ");
		 double a = sc.nextDouble();
		System.out.print("Enter second number: ");
		 double b = sc.nextDouble();
		 
		System.out.println("Choose operation:");
		System.out.println("1. Addition");
		System.out.println("2. Subtraction");
		System.out.println("3. Multiplication");
		System.out.println("4. Division");
		
		int method = sc.nextInt();
		
		switch(method){
			case 1:
			System.out.println("Add:"+ calci.addition(a,b));
			break;
			case 2:
			System.out.println("Sub:"+ calci.subtraction(a,b));
			break;
			case 3:
			System.out.println("Mult:"+ calci.multiple(a,b));
			break;
			case 4:
			if(b != 0){
				System.out.println("Div:"+ calci.division(a,b));
			} else {
				System.out.println("Invalid number");
			}
			break;
			default:
			System.out.println("Invalid choice");
		}

	}
} */


// import java.util.Scanner;

// public class Main {
//     public static void main(String[] args) {

//         Scanner sc = new Scanner(System.in);

//         boolean a = true;

//         while (a) {

//             System.out.println("hai");

//             System.out.println("Do you want to continue? (true/false)");

//             a = sc.nextBoolean();
//         }

//         System.out.println("Program stopped!");

//         sc.close();
//     }
// }


//Basic Calculator


// import java.util.Scanner;

// public class Main {
// 	public static void main(String[] args){
// 		Scanner sc = new Scanner(System.in);
// 		boolean userInput =  true;
// 		while (userInput){
// 			System.out.print("Enter first number:");
// 			int a = sc.nextInt();
// 			System.out.print("Enter second number: ");
// 			int b = sc.nextInt();
			
// 			System.out.println("Choose operation:");
// 			System.out.println("1. Addition");
// 			System.out.println("2. Subtraction");
// 			System.out.println("3. Multiplication");
// 			System.out.println("4. Division");
			
// 			int method = sc.nextInt();
		
// 			switch(method){
// 				case 1:
// 				System.out.println("Add:"+ (a+b));
// 				break;
// 				case 2:
// 				System.out.println("Sub:"+ (a-b));
// 				break;
// 				case 3:
// 				System.out.println("Mult:"+ (a*b));
// 				break;
// 				case 4:
// 				if(b != 0){
// 				System.out.println("Div:"+ (a/b));
// 				} else {
// 				System.out.println("Invalid number");
// 				}
// 				break;
// 				default:
// 				System.out.println("Invalid choice");
// 			}
			
// 			System.out.print("Do you want continue ? (true/false): ");
// 			userInput = sc.nextBoolean();
// 		}
// 	}
// }



////// --------------------- Student Marks and Type Conversion --------------------

/*import java.util.Scanner;

public class Main {
	String studentName = "kaviya";
	int social = 94;
	int maths = 96;
	int tamil = 99;
	int total ;
	
	int calculateTotal(){
		total = social + maths + tamil;
		return total;
	}
	
	double average(){
		return (double) total/3;
	}
	
	public static void main(String[] args){
		Main obj = new Main();
		System.out.println("Student Name :" + obj.studentName);
		System.out.println("Total Mark :" + obj.calculateTotal());
		System.out.println("Average :" + obj.average());
	}
}*/






