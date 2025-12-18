package LeetCodeProblems;

import java.util.Arrays;
import java.util.*;

public class IntersectionUsingBinarySearch {
	public static void main(String arg[])
	{
		int arr1[]= {1,2,2,1};
		int arr2[]= {2,2};
		System.out.println(Arrays.toString(findCommonNumbers(arr1,arr2)));
	}
	static int[] findCommonNumbers(int arr1[],int arr2[])
	{
		Set<Integer> result=new HashSet<>();
		Arrays.sort(arr2);
		for(int i=0;i<arr1.length;i++)
		{
			if(binarySearch(arr2,arr1[i]))
			{
				result.add(arr1[i]);
			}
		}
		int[] res=new int[result.size()];
		int i=0;
		for(int num:result)
		{
			res[i++]=num;
		}
		
		return res;
	}
	static boolean binarySearch(int arr2[],int search_elmt)
	{
		int start=0;
		int end=arr2.length-1;
		while(start<=end)
		{
			int mid=start+(end-start)/2;
			if(arr2[mid]==search_elmt)
			{
				return true;
			}
			else if(arr2[mid]<search_elmt)
			{
				start=mid+1;
			}
			else
			{
				end=mid-1;
			}
		}
		return false;
	}
}
