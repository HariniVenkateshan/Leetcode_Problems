package LeetCodeProblems;

import java.util.Arrays;

public class FlipMatrix {
	public static void main(String arg[]) {
		int arr[][]= {{1,0,1},
					{1,1,0},
					{0,0,0}};
		int ans[][]=invertAndFlip(arr);
		System.out.println(Arrays.deepToString(ans));
	}
	static int[][] invertAndFlip(int arr[][])
	{
		for(int row[]:arr)
		{
			for(int i=0;i<row.length/2;i++)
			{
				swap(row,i,row.length-1-i);
			}
		}
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr[i].length;j++)
			{
				arr[i][j]=arr[i][j]^1;
			}
		}
		return arr;
	}
	static void swap(int row[],int first,int sec)
	{
		int temp=row[first];
		row[first]=row[sec];
		row[sec]=temp;
		
	}

}
