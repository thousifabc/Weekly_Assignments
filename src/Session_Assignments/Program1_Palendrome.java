package Session_Assignments;

public class Program1_Palendrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num=100000001;
		int count=0;
		int original=num;
		int rem;
		while(num>0)
		{
			rem=num%10;
			num=num/10;
			count=count*10+rem;
		}
		if(count==original)
		System.out.println("palendrome");
		else
		{
			System.out.println("not palendrome");
		}

	}

}
