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


public class Main {
	String studentName = "Kaviya Maran";
		int rollNumber = 200343;
		String className = "B.Sc computer science";
		int maths = 54;
		int computerScience = 59;
		int physics = 58;
		
		int calculateMark(){
			int total = maths+computerScience+physics ;
			return total;
		}
		
		void displayDetails(){
			int totalMarks = calculateMark();
			System.out.println("-------Student Report---------");
			System.out.println("Student Name:"+studentName);
			System.out.println("Roll Number:"+ rollNumber);
			System.out.println("Class Name:" + className);
			System.out.println("Maths:" + maths);
			System.out.println("Computer Science:" + computerScience);
			System.out.println("physics:" + physics);
			System.out.println("Total Marks:"+ totalMarks);
		}
		
	
	public static void main(String[] args){
		Main obj = new Main();
		obj.displayDetails();
	}
}