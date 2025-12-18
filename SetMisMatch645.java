package LeetCodeProblems;

import java.util.Arrays;

public class SetMisMatch645 {
	public static void main(String arg[])
	{
		int[] arr= {1,2,2,4};
		System.out.println(Arrays.toString(findMissingAndDuplicateElmt(arr)));
	}
	static int[] findMissingAndDuplicateElmt(int nums[])
	{
		int i=0;
        while(i<nums.length)
        {
            int correct=nums[i]-1;
            if(nums[i]!=nums[correct])
            {
                swap(nums,i,correct);
            }
            else
            {
                i++;
            }
        }
        i=0;
        while(i<nums.length)
        {
            if(nums[i]!=i+1)
            {
                return new int[]{nums[i],i+1};
            }
            else
            {
                i++;
            }
        }
        return new int[]{};
    }
    static void swap(int arr[],int first,int sec)
    {
        int temp=arr[first];
        arr[first]=arr[sec];
        arr[sec]=temp;
    }
}
