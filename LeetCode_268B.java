package LeetCodeProblems;

import java.util.Arrays;

public class LeetCode_268B {
	public static void main(String arg[])
	{
		int arr[]= {3,0,1,4,5,2,9,6,8};
		System.out.println(missingNumber(arr));
		System.out.println(Arrays.toString(arr));
	}
	 static int missingNumber(int[] a) {
	        int i=0;
	        while(i<a.length)
	        {
	     
	           int correct=a[i]-1;
	           if(a[i]>0 && a[i]!=a[correct]) 
	           {
	                swap(a,i,correct);
	           }
	           else
	           {
	                i++;
	           }
	        }
	        for(i=0;i<a.length;i++)
	        {
	            if(a[i]==0)
	            {
	                return i+1;
	            }
	        }
	        return -1;

	       
	        
	    }
	    static void swap(int arr[],int first,int sec)
	    {
	        int temp=arr[first];
	        arr[first]=arr[sec];
	        arr[sec]=temp;

	    }

}
