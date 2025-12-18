package LeetCodeProblems;

public class FirstMissingPositive41 {
	public static void main(String arg[])
	{
		int[] arr= {-1,-2,2,6};
		System.out.println(findMissingSmallestPositive(arr));
	}
	static int findMissingSmallestPositive(int arr[])
	{
		int i=0;
		while(i<arr.length)
		{
			int correct=arr[i]-1;
			if(arr[i]>0 && arr[i]<=arr.length && arr[i]!=arr[correct])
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
