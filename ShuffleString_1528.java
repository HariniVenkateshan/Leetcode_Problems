package LeetCodeProblems;

public class ShuffleString_1528 {
	public static void main(String arg[])
	{
		String str="codeleet";
		int[] arr= {4,5,6,7,0,2,1,3};
		System.out.println(shuffleTheString(str,arr));

	}
	static String shuffleTheString(String str,int[] indices)
	{
		
		char[] shuffle=new char[str.length()];
		for(int i=0;i<indices.length;i++)
		{
			shuffle[indices[i]]=str.charAt(i);
		}
		return new String(shuffle);
	}
}
