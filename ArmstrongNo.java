class ArmstrongNo{
	public static void armstrong(int n)
	{
		int r,count=0,sum=0;
		int temp=n;
		if(n>0)
		{
			while(temp>0)
			{
				temp=temp/10;
				count++;

			}

			temp=n;
			while(temp>0)
			{
				r=temp%10;
				sum=sum+(int)Math.pow(r, count);
				temp=temp/10;

			}

			if(sum==n)
			{
				System.out.println("This number is an Armstrong Number");
			}
			else{
				System.out.println("This number not a Armstrong number.");
			}

		}
		else{
			System.out.println("Enter the positive number.");
		}
	}
}



// class ArmstrongNo {
//     public static void armstrong(int n) {
//         int r, count = 0, sum = 0;
//         int temp = n;

//         if (n > 0) {

//             // Count number of digits
//             while (temp > 0) {
//                 temp = temp / 10;
//                 count++;
//             }

//             temp = n;

//             // Calculate Armstrong sum
//             while (temp > 0) {
//                 r = temp % 10;
//                 sum = sum + (int) Math.pow(r, count);
//                 temp = temp / 10;
//             }

//             if (sum == n) {
//                 System.out.println("This number is an Armstrong Number.");
//             } else {
//                 System.out.println("This number is not an Armstrong number.");
//             }
//         } else {
//             System.out.println("Please enter a positive number.");
//         }
//     }
// }