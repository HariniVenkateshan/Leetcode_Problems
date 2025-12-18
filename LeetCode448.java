package LeetCodeProblems;

import java.util.ArrayList;
import java.util.List;

public class LeetCode448 {
	public static void main(String arg[])
	{
		int arr[]= {4,3,2,7,8,2,3,1};
		System.out.println(findDuplicates(arr));
		
		
	}
	static List<Integer> findDuplicates(int arr[])
	{
		ArrayList<Integer> al=new ArrayList();
		int i=0;
		while(i<arr.length)
		{
			int correct=arr[i]-1;
			if(arr[i]!=arr[correct])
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
			if(arr[i]!=i+1)
			{
				al.add(arr[i]);
			}
		}
		return al;
	}
	static void swap(int arr[],int first,int sec)
	{
		int temp=arr[first];
		arr[first]=arr[sec];
		arr[sec]=temp;
	}
}
