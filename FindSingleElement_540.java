package LeetCodeProblems;

public class FindSingleElement_540 {
	public static void main(String arg[])
	{
		int arr[]= {0,3,3,4,4,7,7};
		System.out.println(findSingleElementInArray(arr));
	}
	static int findSingleElementInArray(int arr[])
	{
		
		int start=0;
		int end=arr.length-1;
		while(start<end)
		{
			int mid=start+(end-start)/2;
			if(mid%2==1)
			{
				mid--;
			}
			if(arr[mid]==arr[mid+1])
			{
				start=mid+2;
			}
			else
			{
				end=mid;
			}
		}
		return arr[start];
	}

}
