//special number is a number whose sumation of digit sum and digit product must be equal to that particular number.
class SpecialNo{
	public static void special(int n)
	{
		int temp=n;
		int r,sum=0,pro=1;
		while(temp>0)
		{
			r=temp%10;
			sum=sum+r;
			temp=temp/10;

		}

		temp=n;
		while(temp>0)
		{
			r=temp%10;
			pro=pro*r;
			temp=temp/10;
		}

		int a=sum+pro;
		if(a==n)
		{
			System.out.println("This number is a special number.");
		}
		else{
			System.out.println("This number is not a special number.");
		}
	}
}