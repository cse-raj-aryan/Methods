// class PrimeComp{
// 	public static void primecom(int n)
// 	{
// 		int count=0;
// 		if(n>0)
// 		{
// 			for(int i=1;i<=n;i++)
// 			{
// 				if(n%i==0)
// 				{
// 					count++;
// 				}
// 			}


// 			if(count==2)
// 			{
// 				System.out.println("This number is called as prime number.");
// 			}
// 			else
// 			{
// 				System.out.println("This number is called as composite number.");
// 			}
// 		}
// 	}
// }


// another logic

class PrimeComp{
	public static void primecom(int n)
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

			if(count==0)
			{
				System.out.println("This number is a prime number.");
			}
			else{
				System.out.println("This number is a composite number.");
			}
		}
		else
		{
			System.out.println("Enter a positive number..");
		}
	}

}