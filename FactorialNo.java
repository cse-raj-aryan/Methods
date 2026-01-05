class FactorialNo{
	public static void fact(int n)
	{
		int facto=1;
		for(int i=1;i<=n;i++)
		{
			facto=facto*i;
		}
		System.out.println("The Factorila of the "+n+" is: "+facto);
	}
}