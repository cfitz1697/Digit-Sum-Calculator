import java.util.Scanner;
public class Q3 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter a 3 digit # between 0 and 1000: ");
		int num = input.nextInt();
		
		int dig1 = num % 10;
		int remnum = num /10;
		int dig2 = remnum % 10;
		remnum = remnum / 10;
		int dig3 = remnum % 10;
		
		int sum = dig1 + dig2 + dig3;
		
		System.out.println("The sum of the digits of "+num+" is "+sum);
		
		
	}
	
}
