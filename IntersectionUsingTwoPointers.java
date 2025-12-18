package LeetCodeProblems;

import java.util.Arrays;
import java.util.*;

public class IntersectionUsingTwoPointers {
	public static void main(String arg[])
	{
		int arr1[]= {1,2,2,1,3};
		int arr2[]= {2,2,4,3};
		Arrays.sort(arr1);
		Arrays.sort(arr2);
		System.out.println(Arrays.toString(findCommonElements(arr1,arr2)));
		
	}
	static int[] findCommonElements(int arr1[],int arr2[])
	{
		int i=0;
		int j=0;
		Set<Integer> result=new HashSet<>();
		while(arr1.length>i &&arr2.length>j)
		{
			if(arr1[i]==arr2[j])
			{
				result.add(arr1[i]);
				i++;
				j++;
			}
			else if(arr1[i]<arr2[j])
			{
				i++;
			}
			else
			{
				j++;
			}
		}
		int[] res=new int[result.size()];
		i=0;
		for(int num:result)
		{
			res[i++]=num;
		}
		return res;
	}

}
