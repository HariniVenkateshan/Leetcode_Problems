package LeetCodeProblems;
import java.util.*;
public class InterSectionOfTwoArraysII_350 {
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
			int k=0;
//			ArrayList<Integer> result=new ArrayList<>();
			int result[]=new int[arr1.length];
			while(arr1.length>i &&arr2.length>j)
			{
				if(arr1[i]==arr2[j])
				{
					result[k++]=arr1[i];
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
//			i=0;
//			int[] res=new int[result.size()];
//			for(int num:result)
//			{
//				res[i++]=num;
//			}
			return result;
	
		}

	}
