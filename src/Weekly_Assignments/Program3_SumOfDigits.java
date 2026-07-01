package Weekly_Assignments;

public class Program3_SumOfDigits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num=12345;
		int count=0;
		int temp=0;
		while(num>0)
		{
			temp=num%10;
			num=num/10;
			count=count+temp;
			
		}
		System.out.println("sum is "+count);

	}

}
