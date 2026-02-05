package string_monuBhaiya;

public class Compare_Strings {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s1="Kunal";
		String s2="Komal";
		System.out.println(lexcompare(s1,s2));

	}
	public static int lexcompare(String s1, String s2) {
		if(s1==s2) {
			return 0;
		}
		int min= Math.min(s1.length(), s2.length());
		for(int i=0;i<min;i++) {
			if(s1.charAt(i)!=s2.charAt(i)) {
				return s1.charAt(i)-s2.charAt(i);
			}
		}
		return s1.length()-s2.length();
	}

}
