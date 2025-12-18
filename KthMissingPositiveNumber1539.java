package LeetCodeProblems;

public class KthMissingPositiveNumber1539 {
	public static void main(String arg[])
	{
		int arr[]= {2,3,5,7,11};
		int k=5;
		System.out.println(findMissingNumber(arr,k));
	}
	static int findMissingNumber(int arr[],int k)
	{
		int count=0;
		
		for(int i=1;i<=arr[arr.length-1];i++)
		{
			boolean contain=false;
			for(int j=0;j<i &&i>arr.length;j++)
			{
				if(i==arr[j])
				{
					contain=true;
					break;
				}
			}
			if(contain==false)
			{
				count++;
				
				if(count==k)
				{
					return i;
				}
			}
		}
		return -1;
	}

	

}
