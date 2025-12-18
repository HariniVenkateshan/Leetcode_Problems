package LeetCodeProblems;

import java.util.Arrays;

public class TwoSum {
	public static void main(String arg[])
	{
		int[] arr= {2,7,9,11};
		int target=9;
		System.out.println(Arrays.toString(findTwoSumIndex(arr,target)));

	}
	public static int[] findTwoSumIndex(int arr[],int target)
	{
		int start=0;
		int end=arr.length-1;
		while(start<=end)
		{
			if(arr[start]+arr[end]==target)
			{
				return new int[] {start+1,end+1};
			}
			else if(arr[start]+arr[end]<target)
			{
				start++;
			}
			else
			{
				end--;
			}
		}
		return new int[] {-1,-1};
	}
	
}
