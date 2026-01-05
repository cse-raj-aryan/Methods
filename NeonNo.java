//Neon number is a number whose first do the square of the number then the sum of digit of that squared number must be equal to the actual number
class NeonNo{
	public static void neon(int n)
	{
		int temp=n;
		int r,sum=0;
		if(n>0)
		{
			int b=n*n;

			while(b>0)
			{
				r=b%10;
				sum=sum+r;
				b=b/10;
			}

			if(temp==sum)
			{
				System.out.println("This number is neon number");
			}
			else
			{
				System.out.println("This number is not neon number.");
			}
		}
	}
}