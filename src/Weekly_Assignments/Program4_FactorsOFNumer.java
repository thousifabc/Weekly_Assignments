package Weekly_Assignments;

public class Program4_FactorsOFNumer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int  num=11;
		int count=0;
		int i;
		for( i=1;i<=num;i++)
		{
			if(num%i==0)
			{
				System.out.println(""+i);	
				count=count++;
				
			}
		}
		System.out.println(count);

  }

}
