package LeetCodeProblems;

import java.util.Arrays;

public class NoOfNegativeNumbers {
	public static void main(String arg[]) {
		int arr[][]= {
				{4,3,2,-1},
				{3,2,1,-1},
				{1,0,-1,-2},
				{-1,-1,-2,-3}
		};
//		int count=0;
//		for(int i=0;i<arr.length;i++)
//		{
//			int start=0;
//			int end=arr[i].length-1;
//			while(start<=end)
//			{
//				int mid=start+(end-start)/2;
//				if(arr[i][mid]>=0)
//				{
//					start=mid+1;
//				}
//				else 
//				{
//					end=mid-1;
//				}
//			}
//			count=count+arr[i].length-start;
//		}
//		System.out.println(count);
		System.out.println(NoOfNegative(arr));
	}
	static int NoOfNegative(int arr[][])
	{
		int count=0;
		for(int i=0;i<arr.length;i++)
		{
			count=count+findInRows(arr,i);
		}
		return count;
	}
	static int findInRows(int[][] arr,int row)
	{
		int start=0;
		int end=arr[row].length-1;
		while(start<=end)
		{
			int mid=start+(end-start)/2;
			if(arr[row][mid]>=0)
			{
				start=mid+1;
			}
			else
			{
				end=mid-1;
			}
		}
		return arr[row].length-start;
	}

}
