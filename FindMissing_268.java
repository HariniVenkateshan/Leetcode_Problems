package LeetCodeProblems;

import java.util.Arrays;

public class FindMissing_268 {
	public static void main(String arg[])
	{
		int[] arr= {3,4,2,1,0};
		int missing_elmt=findMissing(arr);
		System.out.println(Arrays.toString(arr));
		System.out.println(missing_elmt);
	}
	static int findMissing(int arr[])
	{
		int i=0;
		while(i<arr.length)
		{
			int correct=arr[i];
			if(arr[i]<arr.length && arr[i]!=arr[correct])
			{
				swap(arr,i,correct);
			}
			else
			{
				i++;
			}
			
		}
		for(i=0;i<arr.length;i++)
		{
			if(arr[i]!=i)
			{
				return i;
			}
		}
		return arr.length;
	}
	static void swap(int arr[],int first,int sec)
	{
		int temp=arr[first];
		arr[first]=arr[sec];
		arr[sec]=temp;
	}

}
