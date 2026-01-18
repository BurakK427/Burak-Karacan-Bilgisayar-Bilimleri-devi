
public class Methods {

	public static int sum(int a, int b) {
		return a + b;
	}

	public static int multiple(int a, int b) {
		return a * b;
	}

	// Area of sphere
	public static double areaSphere(double r) {
		return Math.PI * Math.pow(r, 2);
	}

	// Average of Notes
	public static double averageOfNotes(double firstMid, double secondMid, double finalExam) {
		double totalPoint = firstMid * 0.3 + secondMid * 0.3 + finalExam * 0.4;
		return totalPoint;
	}

	public static void main(String[] args) {

		int sum = sum(3, 5);
		int multiply = multiple(3, 5);
		double result = areaSphere(5);
		double average = averageOfNotes(47, 60, 55);

		System.out.print("average of Muhammed: " + average);
		System.out.println(result);
		System.out.println(sum + " " + multiply);

		int number = 97;
		int result1 = countFactors(number);
		boolean result2 = isPrime(result1);
		System.out.println(number + " is  a prime: " + result2);

	}

	public static int countFactors(int number) {
		int countOfFactors = 1;
		for (int i = 1; i <= number/2; i++) {
			if (number % i == 0) {
				countOfFactors++;
			}
		}

		return countOfFactors;
	}

	public static boolean isPrime(int number) {
		/*if(number == 2) {
			return true;
		}else {
			return false;
		}*/
		return number == 2 ? true : false;
	}

}
