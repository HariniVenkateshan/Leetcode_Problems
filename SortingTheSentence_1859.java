package LeetCodeProblems;

import java.util.Arrays;

public class SortingTheSentence_1859 {
	public static void main(String arg[])
	{
		String str="Hrni2 Haii1 you5 are4 How3";
		System.out.println(sortTheSentence(str));
	}
	static String sortTheSentence(String str)
	{
		int count=0;
		for(int i=0;i<str.length();i++)
		{
			if(str.charAt(i)==' ')
			{
				count++;
			}
		}
		String sent[]=new String[count+1];
		StringBuilder word=new StringBuilder();
		int j=0;
		for(int i=0;i<str.length();i++)
		{
			char ch=str.charAt(i);
			if(ch!=' ')
			{
				word.append(ch);
			}
			else
			{
				sent[j]=word.toString();
				j++;
				word.delete(0,word.length());
			}
		}
		if(word.length()!=0)
		{
			sent[j]=word.toString();
		}
		return sort(sent,count);
	}
	static String sort(String[] words, int count)
	{
		for(int i=0;i<=count;i++)
		{
			for(int j=1;j<words.length-i;j++)
			{
				int len1=words[j-1].length();
				int len2=words[j].length();
				if(words[j-1].charAt(len1-1)<words[j].charAt(len2-1))
				{
					continue;
				}
				else
				{
					String temp=words[j-1];
					words[j-1]=words[j];
					words[j]=temp;
				}
				
			}
	
		}
		int i=0;
		StringBuilder sentence=new StringBuilder();
		for(String w:words)
		{
			sentence.append(w.substring(0,w.length()-1)+" ");
			
		}
		return sentence.toString();
	}

}
