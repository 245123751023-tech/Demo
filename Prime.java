abstract class Ab
{
	public abstract  boolean check(int n);
}


class Solution extends Ab
{
	public boolean check(int n)
	{
		if(n<=1) return false;
		for(int i=2;i<n;i++)
		{
			if(n%i==0) return false;
		}
		return true;
	}
}


public class Prime
{
	public static void main(String args[])
	{
		int n = 9;
		Solution s = new Solution();
		boolean result = s.check(n);
		System.out.println(result);
	}
}
