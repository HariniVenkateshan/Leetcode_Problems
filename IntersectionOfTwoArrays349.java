package LeetCodeProblems;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class IntersectionOfTwoArrays349 {
	public static void main(String arg[])
	{
		int arr1[]= {4,9,5,6};
		int arr2[]= {9,4,6,7,9};
		System.out.println(Arrays.toString(findCommonNumbers(arr1,arr2)));
	}
	static int[] findCommonNumbers(int arr1[],int arr2[])
	{
		Set<Integer> hs=new HashSet<Integer>();
		Set<Integer> result=new HashSet<>();
		for(int i=0;i<arr1.length;i++)
		{
			hs.add(arr1[i]);
		}
		for(int num:arr2)
		{
			if(hs.contains(num))
			{
				result.add(num);
			}
		}
		int i=0;
		int[] intersectArray=new int[result.size()];
		for(int num:result)
		{
			intersectArray[i++]=num;
		}
		return intersectArray;
	}

}
