package LeetCodeProblems;

public class IPAddress_1108 {
	public static void main(String arg[])
	{
		
		String ip="1.1.1.1";
		System.out.println(defangIp1(ip));
		
	}
	static String defangIp1(String address)
	{
		String str="";
		for(int i=0;i<address.length();i++) 
		{
			if(address.charAt(i)=='.')
			{                              //This approach is taken more time to run this code.
				str=str+"[.]";             //Because everytime to concate in a str, its created a new string.
			}
			else {
				str=str+address.charAt(i);
			}
		}
		return str;
	}
	static String defangIp2(String address)
	{
		StringBuilder str=new StringBuilder();
		for(int i=0;i<address.length();i++)
		{
			if(address.charAt(i)=='.')
			{
				str.append("[.]");          //This is  0 runtime.  Because of using stringBuilder
			}                               //Concept to append with previous string. Not create a new string.
			else
			{
				str.append(address.charAt(i));
			}
		}
		return str.toString();
	}

}
