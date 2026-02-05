package string_monuBhaiya;

public class DuplicateRemove {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="aaabbccddaa";
		String ans=remove(str);
		System.out.println(ans);

	}
	public static String remove(String str) {
		String ans="";
		for(int i=1;i<str.length();i++) {
			if(str.charAt(i)!=str.charAt(i-1)) {
				ans=ans+str.charAt(i-1);
			}
		}
		ans=ans+str.charAt(str.length()-1);
		return ans;
	}

}
