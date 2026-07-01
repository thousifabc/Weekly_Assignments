package Weekly_Assignments;

public class Program2_CountDigit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num=1238904891;
		int count=0;
		while(num>0)
		{
			num=num/10;
			count++;
		}
		System.out.println("count is "+count);

	}

}
