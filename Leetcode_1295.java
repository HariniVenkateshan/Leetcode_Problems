package LeetCodeProblems;

public class Leetcode_1295 {
	public static void main(String arg[])
	{
		int nums[]= {12,456,2,7,78651};
		int n,even=0,count;
		for(int i=0;i<nums.length;i++)
		{ 
			n=nums[i];
			count=0;
			while(n>0)
			{
				count++;
				n=n/10;
			}
			if(count%2==0)
				even++;
		}
		System.out.println("Even Number of Digits"+even);
	}

}
