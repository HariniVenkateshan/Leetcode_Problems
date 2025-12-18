package LeetCodeProblems;

public class ContainsDuplicate217 {
	public static void main(String arg[])
	{
		int[] arr= {0,1,4,3,3,10};
		System.out.println(checkContains(arr));
	}
	static boolean checkContains(int arr[]) {
		if(arr.length==1)
		{
			return true;
		}
		for(int i=0;i<arr.length;i++)
		{
			for(int j=1;j<arr.length-i;j++) {
				if(arr[j]==arr[j-1])
				{
					return true;
				}
				if(arr[j-1]>arr[j])
				{
					swap(arr,j-1,j);
				}
			}
		}
		return false;
	}
	static void swap(int arr[],int first,int sec) {
		arr[first]=arr[first]+arr[sec];
		arr[sec]=arr[first]-arr[sec];
		arr[first]=arr[first]-arr[sec];
	}

}
