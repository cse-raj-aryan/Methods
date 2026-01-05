class CompositeNo{
	public static void composite(int n)
	{
		int count=0;
		if(n>0)
		{
			for(int i=2;i<n;i++)
			{
				if(n%i==0)
				{
					count++;
				}
			}
			if(count!=0)
			{
				System.out.println("This number is composite number.");
			}
			else{
				System.out.println("This number is not a composite number.");
			}
		}
	}
}