package day2;

public class Project9_CharacterCase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        char ch='8';
        if(ch>='A' && ch<='Z')
        {
        	System.out.println("upper case");
        }
        else if(ch>='a'&&ch<='z')
        {
        	System.out.println("lower case");
        }
        else if(ch>='0' && ch<='9')
        {
        	System.out.println("digit");
        }
        else
        {
        	System.out.println("special character");
        }
	}

}
