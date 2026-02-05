package string_monuBhaiya;

public class OddEvenCharacter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="abcg";
        String ans=oddEven(str);
        System.out.println(ans);
	}
	public static String oddEven(String str) {
		//even character with the character having just higher ASCII code 
		//every odd character with the character having just lower ASCII code.
		String ans="";
		for(int i=0;i<str.length();i++) {
			if(i%2==0) {
				int asc=str.charAt(i)-'a';
				ans=ans+(char)('a'+(asc+1));
			}
			else {
				int asc=str.charAt(i)-'a';
				ans=ans+(char)('a'+(asc-1));

			}
		}
		return ans;
	}

}
