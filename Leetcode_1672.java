package LeetCodeProblems;

public class Leetcode_1672 {
	public static void main(String arg[])
	{
		int acc[][]= {{1,5},{7,3},{13,5}};
		int max=0,w=0;
		for(int i[]:acc)
		{
			w=find_wealth(i);
			max=maxWealth(w,max);
		}
		System.out.println(max);
	}
	static int maxWealth(int wealth,int max_wealth)
	{
		if(max_wealth<wealth)
		{
			max_wealth=wealth;
		}
		return max_wealth;
	}
	static int find_wealth(int[] cus) {
		int wealth=0;
		for(int j:cus)
		{
			wealth=wealth+j;
		}
		return wealth;
	}

}
