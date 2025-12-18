package LeetCodeProblems;

public class LeetCode_744 {
	public static void main(String arg[])
	{
		char[] letters= {'c','f','j'};
		char target='d';
		System.out.println(findSmallestGreaterThanTarget(letters,target));
	}
    public static char findSmallestGreaterThanTarget(char ltrs[],char tar){
    	int start=0;
    	int end=ltrs.length-1;
    	while(start<=end)
    	{
    		int mid=(start+end)/2;
    		if(tar<ltrs[mid]) {
    			end=mid-1;
    		}
    		else 
    		{
    			start=mid+1;
    		}                                
    		
    	}
    	return ltrs[start%ltrs.length];
    	
    	
    }
}
