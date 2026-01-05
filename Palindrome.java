class Palindrome{
	public static void palindrome(int n)
	{
		int temp=n;
		int rem=0,rev=0;
		if(n>0)
		{
			while(n>0)
			{
				rem=n%10;
				rev=(rev*10)+rem;
				n=n/10;
			}

			if(temp==rev)
			{
				System.out.println("This number is a palindrome number.");
			}
			else{
				System.out.println("This number is not a palindrome number");
			}
		}
		else{
			System.out.println("Enter a positive number.");
		}
	}
}