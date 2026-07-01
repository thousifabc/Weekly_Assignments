package day2;

public class Project4_ElseIf {

	public static void main(String[] args) {
    int num=10;
    if(num==0) {
    	System.out.println("zero number");
    }
    else if(num%2==0) {
    	System.out.println("Even number");
    }
    else if(num%5==0) {
    	System.out.println("multiple of 5");
    }
    else {
    	System.out.println("could not guess");
    }
	}

}
