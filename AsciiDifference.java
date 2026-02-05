package string_monuBhaiya;

public class AsciiDifference {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="acb";
		String ans=diffChar(str);
		System.out.println(ans);
	}
	public static String diffChar(String str) {
		//a2c-1b
		String ans=""+str.charAt(0);
		for(int i=1;i<str.length();i++) {
			int diff=str.charAt(i)-str.charAt(i-1);
			ans=ans+diff+str.charAt(i);
		}
		return ans;		
	}
	

}
