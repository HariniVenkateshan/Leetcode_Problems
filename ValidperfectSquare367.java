package LeetCodeProblems;

public class ValidperfectSquare367 {
	public static void main(String arg[])
	{
		int n=49;
		System.out.println(validPerfectSquare(n));
	}
	static boolean validPerfectSquare(int n)
	{
		int start=0;
		int end=n/2;
		while(start<=end)
		{
			long mid=start+(end-start)/2;
			if(mid*mid==n)
			{
				return true;
			}
			else if(mid*mid<n)
			{
				start=(int)mid+1;
			}
			else
			{
				end=(int)mid-1;
			}	
		}
		return false;
	}

}
