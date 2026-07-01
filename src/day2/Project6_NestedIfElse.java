package day2;

public class Project6_NestedIfElse {

	public static void main(String[] args) 
{
     int age=18; char gender='M';
     
     if(age==18) {
    	 System.out.println("Congrats on oyur first vote");
    	 if(gender=='F') 
    	 {
    		 System.out.println("please vote girl");
    	 }
    	 else 
    	 {
    		 System.out.println("please vote for boy");
    	 }
     }
     if(age>=18) {
    	 System.out.println("you can vote");
     }
     else 
     {
    	 System.out.println("you cannot vote");
     }
  }

}
