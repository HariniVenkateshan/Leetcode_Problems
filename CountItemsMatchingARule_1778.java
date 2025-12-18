package LeetCodeProblems;

import java.util.ArrayList;
import java.util.*;

public class CountItemsMatchingARule_1778 {
	public static void main(String arg[])
	{
		ArrayList<ArrayList<String>> list=new ArrayList<ArrayList<String>>();
		Scanner sc=new Scanner(System.in);
		System.out.println("How many list?");
		int n=sc.nextInt();
		for(int i=0;i<n;i++)
		{
			list.add(new ArrayList());
		}
		for(int i=0;i<list.size();i++)
		{
			System.out.println("Enter the list "+(i+1)+"values");
			sc.next();
			System.out.print("Type:");
			list.get(i).add(sc.nextLine());
			System.out.print("color");
			list.get(i).add(sc.nextLine());
			System.out.print("name");
			list.get(i).add(sc.nextLine());
		}
		System.out.println("Enter the rulekey");
		String rulekey=sc.nextLine();
		String rulevalue=sc.nextLine();
		System.out.println("Matches:"+matchingRule(list,rulekey,rulevalue));
		
		
	}
	static int matchingRule(ArrayList<ArrayList<String>> list,String key,String value)
	{
		int i;
		if(key.equals("type"))
		{
			i=0;
		}
		else if(key.equals("color"))
		{
			i=1;
		}
		else
		{
			i=2;
		}
		int count=0;
		for(List<String> li:list)
		{
			if(value.equals(li.get(i)))
			{
				count++;
			}
		}
		return count;
	}

}
