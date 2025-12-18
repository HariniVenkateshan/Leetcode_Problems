package LeetCodeProblems;

public class FindMinimumIndexOfTargetElement {
	public static void main(String arg[])
	{
		int arr[]= {2,3,7,9,10,8,3,1,1};
		int target=10;
		int peak=findPeakElement(arr,target);
		int minimum=findMinimumIndex(arr,target,0,peak);
		if(arr[minimum]!=target)
		{
			System.out.println(findMinimumIndex(arr,target,peak,arr.length-1));
		}
		else
		{
			System.out.println(minimum);
		}
			
	}

	public static int findPeakElement(int a[],int target)
	{
		int start=0;
		int end=a.length-1;
		while(start<end)
		{
			int mid=start+(end-start)/2;
			if(a[mid]>a[mid+1])
			{
				end=mid;
			}
			else
			{
				start=mid+1;
			}
		}
		return start;
	}
	public static int findMinimumIndex(int nums[],int target,int start,int end)
	{
		if(nums[start]<nums[end])
		{
			while(start<=end)
			{
				int mid=start+(end-start)/2;
				if(target>nums[mid])
				{
					start=mid+1;
				}
				else if(target<nums[mid])
				{
					end=mid-1;
				}
				else
					return mid;
			}
			return start;
		}
		else
		{
			while(start<=end)
			{
				int mid=start+(end-start)/2;
				if(target>nums[mid])
				{
					end=mid-1;
				}
				else if(target<nums[mid])
				{
					start=mid+1;
				}
				else
					return mid;
			}
			return start;
		}
	}
}
