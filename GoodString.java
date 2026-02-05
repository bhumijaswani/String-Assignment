package string_monuBhaiya;

public class GoodString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="cbaeicde";
		//String good="aeiou";
		//System.out.println(checkVowels(good));
		System.out.println(correctFun(str));

	}
	public static int correctFun(String str) {
		int count=0;
		int max=0;
		for(int i=0;i<str.length();i++) {
			if(str.charAt(i)=='a'||str.charAt(i)=='e'||str.charAt(i)=='i'||str.charAt(i)=='o'||str.charAt(i)=='u') {
				count=count+1;
				max=Math.max(max, count);
			}
			else {
				count=0;
			}
		}
		return max;
	}
	/*public static int goodString(String str) {
		int max=0;
		for(int i=0;i<str.length();i++) {
			for(int j=i+1;j<=str.length();j++) {
				String sub= str.substring(i,j);
				if(checkVowels(sub)==true) {
					//System.out.println(sub);
					max=Math.max(sub.length(), max);	
				}	
			}
		}
		return max;
	}
	public static boolean checkVowels(String str) {
		int i=0;
		while(i<str.length()) {
			if(str.charAt(i)=='a'||str.charAt(i)=='e'||str.charAt(i)=='i'||str.charAt(i)=='o'||str.charAt(i)=='u') {
				i++;
			}
			else {
				return false;
			}
			}
		return true;
	}*/

}
