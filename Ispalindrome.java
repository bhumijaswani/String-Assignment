package string_monuBhaiya;

public class Ispalindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="a";
		System.out.println(check_palindrome(str));

	}
	public static boolean check_palindrome(String str) {
		int i=0;
		int j=str.length()-1;
		while(i<j) {
			if(str.charAt(i)!=str.charAt(j)) {
				return false;
			}
			i++;
			j--;
		}
		return true;
	}

}
