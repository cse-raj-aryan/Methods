//HarshadNo is a number whose sum of digit is a proper divisor of that particular number
class HarshadNo{
	public static void harshad(int n)
	{
		int temp=n;
		if(n>0){
		int r,sum=0;
		while(n>0)
		{
			r=n%10;
			sum=sum+r;
			n=n/10;
		}

		if(temp%sum==0)
		{
			System.out.println("This number is a Harshad number.");
		}
		else{
			System.out.println("This number is not a Harshad number.");
		}
	}
	}
}