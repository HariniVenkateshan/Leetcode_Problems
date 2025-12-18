package LeetCodeProblems;

public class NoOfNegativeNumbers2 {
	public static void main(String arg[])
	{
		int arr[][]= {
				{4,3,2,-1},
				{3,2,-1,-1},
				{1,-1,-3,-2},
				{-1,-1,-2,-3}
		};
		int row=0;
		int col=arr.length-1;
		int count=0;
		while(row<arr.length && col>=0)
		{
			if(arr[row][col]>=0)
			{
				row++;
			}
			else
			{
				count=count+arr.length-row;
				col--;
			}
		}
		System.out.println(count);
		
		
	}

}
