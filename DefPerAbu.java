// let take any number suppose 10 so for between 1 to less than 10 check for its divisor and sum all 
// that divisor if that sum is less than the actual number then that is deficient number..if the sum is greater than actual number then
// the number is Abundant and if the sum is equals to the actual number then the number is perfect number.


import java.util.Scanner;
class DefPerAbu{
	public static void deficient(int n)
	{
		int sum=0;
			if(n>0)
			{
				for(int i=1;i<n;i++)
				{
					if(n%i==0)
					{
						sum=sum+i;
					}
				}

				if(sum<n)
				{
					System.out.println("This number is deficient number.");
				}
				else if(sum>n)
				{
					System.out.println("This number is Abundant number.");
				}
				else
				{
					System.out.println("This number is perfect number.");
				}

			}
	}
}