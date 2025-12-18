package LeetCodeProblems;

import java.util.Arrays;

public class LeetCode_268 {
	public static void main(String arg[])
	{
		int[] arr= {3,0,1};
		findMissing(arr);
		System.out.println(Arrays.toString(arr));
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]!=i)
			{
				System.out.println(i);
			}
		}
	}
	static void findMissing(int arr[])
	{
		int i=0;
		while(i<arr.length)
		{
			int correct=i;
			if(arr[i]>arr.length)
				i++;
			else if(arr[i]==correct)
			{
				i++;
			}
			else
			{
				swap(arr,arr[i],correct);
			}
			
		}
		
	}
	static void swap(int arr[],int first,int sec)
	{
		int temp=arr[first];
		arr[first]=arr[sec];
		arr[sec]=temp;
	}
}
