class Disarium
{
	public static void disarium(int n)
	{
		int count=0,r,sum=0;
		int temp=n;
		if(n>0)
		{
			while(n>0)
			{
				n=n/10;
				count++;
			}

			n=temp;
			while(n>0)
			{
				r=n%10;
				sum=sum+(int)Math.pow(r,count--);
				n=n/10;
			}

			if(temp==sum)
			{
				System.out.println("This number is a Disarium number.");
			}
			else{
				System.out.println("This number is not a Disarium number.");
			}
		}
		else{
			System.out.println("Enter a positive number.");
		}
	}
}