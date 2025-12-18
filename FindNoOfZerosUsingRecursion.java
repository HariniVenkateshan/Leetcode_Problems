package LeetCodeProblems;

public class FindNoOfZerosUsingRecursion {
	public static void main(String arg[])
	{
		int n=97060;
		System.out.println(findNoOfZeros(n,0));
	}
	static int findNoOfZeros(int n,int count)
	{
		if(n==0)
			return count;
		if(n%10==0)
			count++;
		return findNoOfZeros(n/10,count);
	}
}
