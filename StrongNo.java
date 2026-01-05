class StrongNo{
	public static void strongno(int n)
	{
		if(n>0)
		{
			int temp=n;
			int r,sum=0;
			while(n>0)
			{
				r=n%10;
				int pro=1;
				for(int i=1;i<=r;i++)
				{
					pro=pro*i;
				}
				sum=sum+pro;
				n=n/10;
			}
			if(sum==temp)
			{
				System.out.println("This number is a strong no.");
			}
			else{
				System.out.println("This number is not strong number");
			}

		}
		else{
			System.out.println("Enter a positive number.");
		}
	}
}