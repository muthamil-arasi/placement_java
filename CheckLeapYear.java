package conditionalStatements;

public class CheckLeapYear {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Check Leap Year or Not (Input: 2024 → Output: Leap Year)
		
		int num=2025;
		if(num%4==0) {
			System.out.print("leap year");
		}
		else {
			System.out.print("not a leap year");
		}
		
		
		// it will works for 1990
//		if (num % 400 == 0) {
//            System.out.println("Leap Year");
//        }
//        else if (num % 100 == 0) {
//            System.out.println("Not a Leap Year");
//        }
//        else if (num % 4 == 0) {
//            System.out.println("Leap Year");
//        }
//        else {
//            System.out.println("Not a Leap Year");
//        }

	}

}
