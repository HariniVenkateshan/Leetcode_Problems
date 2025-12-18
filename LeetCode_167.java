package LeetCodeProblems;

import java.util.Arrays;

public class LeetCode_167 {
	public static void main(String arg[])
	{
		int a[]= {2,3,5,7,11,15};
		int target=13;
//		int peak=findPeak(a,target);
//		System.out.println(peak);
		System.out.println(Arrays.toString(twoSum(a,0,a.length-1,target)));
	}
//	static int findPeak(int a[],int target)
//	{
//		int start=0;
//		int end=a.length-1;
//		while(start<=end)
//		{
//			int mid=start+(end-start)/2;
//			if(a[mid]>target)
//			{
//				end=mid-1;
//			}
//			else if(a[mid]<target)
//			{
//				start=mid+1;
//			}
//			else
//			{
//				return mid;
//			}
//		}
//		return end;
//	}
	static int[] twoSum(int a[],int start,int end,int target)
	{
		while(start<=end)
		{
			if(a[start]+a[end]==target)
			{
				return new int[] {start,end};
			}
			else if(a[start]+a[end]>target)
			{
				end--;
			}
			else
			{
				start++;
			}
		}
		return new int[] {-1,-1};
	}
	

}
