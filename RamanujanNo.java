// class RamanujanNo{
// 	public static void ram(int n)
// 	{
// 		int sum=0,temp=n,r,a;
// 		int rem=0,rev=0;
// 		if(n>0)
// 		{
// 			while(n>0)
// 			{
// 				r=n%10;
// 				sum=sum+r;
// 				n=n/10;
// 			}

// 			n=temp;

// 			while(n>0)
// 			{
// 				rem=n%10;
// 				rev=(rev*10)+rem;
// 				n=n/10;
// 			}

// 			a=sum*rev;

// 			if(a==temp)
// 			{
// 				System.out.println("This number is Ramanujan Number.");
// 			}
// 			else{
// 				System.out.println("This number is not a Ramanujan number.");
// 			}


// 		}
// 		else{
// 			System.out.println("Enter a positive number");
// 		}
// 	}
// }




class RamanujanNo
{
    public static void ram(int n)
    {
        if(n < 0)
        {
            System.out.println("Enter a positive number");
            return;
        }

        int sum = 0, temp = n, r;
        int rem = 0, rev = 0;

     
        while(n > 0)
        {
            r = n % 10;
            sum = sum + r;
            n = n / 10;
        }

        int a=sum;  

      
        while(sum > 0)
        {
            rem = sum % 10;
            rev = (rev * 10) + rem;
            sum = sum / 10;
        }

        int b= a * rev;

        if(temp==b)
            System.out.println("This number is Ramanujan Number.");
        else
            System.out.println("This number is not a Ramanujan Number.");
    }
}
