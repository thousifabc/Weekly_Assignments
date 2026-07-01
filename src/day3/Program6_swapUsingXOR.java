package day3;

public class Program6_swapUsingXOR {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num1=5;
		int num2=7;
		num1=num1^num2;
		num2=num1^num2;
		num1=num1^num2;
		System.out.println("num1 is "+num1);
		System.out.println("num2 is "+num2);

		

	}

}
