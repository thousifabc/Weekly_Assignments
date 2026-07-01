package Weekly_Assignments;

public class Program5_Febonacci {

	 public static void main(String[] args) {
	        int n = 10; // Number of terms to print
	        int a = 0, b = 1;

	        System.out.println("Fibonacci Series up to " + n + " terms:");

	        for (int i = 1; i <= n; i++) {
	            System.out.print(a + " ");

	            // Calculate the next term
	            int c = a + b;
	            
	            // Swap variables
	            a = b;
	            b = c;
	        }
	    }

}
