package string_monuBhaiya;

public class Toggle_Case {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="abC";
		String ans=changeCase(s);
		System.out.println(ans);

	}
	public static String changeCase(String str) {
		String ans="";
		for(int i=0;i<str.length();i++) {
			if(Character.isLowerCase(str.charAt(i))) {
				int indx=str.charAt(i)-'a';
				char uc= (char)('A'+indx);
				//char uc= Character.toUpperCase(str.charAt(i));
				ans=ans+uc;
			}
			else {
				//char lc= Character.toLowerCase(str.charAt(i));
				int indx=str.charAt(i)-'A';
				char lc= (char)('a'+indx);
				ans=ans+lc;			
			}
		}
		return ans;
	}

}
