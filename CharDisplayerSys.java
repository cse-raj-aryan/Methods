class CharDisplayerSys{
	public static void series(char s,char e)
	{
		if(s<e)
		{
			System.out.println("Forward series: ");
			for(char i=s;i<=e;i++)
			{
				System.out.print(i+" ");
			}
			System.out.println();
		}
		else if(s>e)
		{
			System.out.println("Backward series: ");
			for(char i=s;i>=e;i--)
			{
				System.out.print(i+" ");
			}
			System.out.println();
		}
		else{
			System.out.println("Invalid input");
		}
	}
}