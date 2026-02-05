package string_monuBhaiya;

public class Compression1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="aaabbccds";
		String ans= rightcode(str);
		System.out.println(ans);

	}
	public static String compress(String str) {
		String ans="";
		int arr[]= new int[52];
		for(int i=0;i<str.length();i++) {
			if(Character.isLowerCase(str.charAt(i))) {
				int k= str.charAt(i)-'a'+26;
				arr[k]=arr[k]+1;
			}
			else {
				int j= str.charAt(i)-'A';
				arr[j]=arr[j]+1;
			}
		}
		for (int x = 0; x < arr.length; x++) {
		    if (arr[x] > 0) {
		        if (x > 25) {
		            ans = ans + (char) ('a' + x - 26) + arr[x];
		        } else {
		            ans = ans + (char) ('A' + x) + arr[x];
		        }
		    }
		}

		return ans;
	
	}
	public static String rightcode(String str) {
		int count=1;
		int i=1;
		String ans="";
		while(i<str.length()) {
			if(str.charAt(i)==str.charAt(i-1)) {
				count=count+1;
			}
			else {
				ans=ans+str.charAt(i-1)+count;
				count=1;
			}
			i++;
		}
		ans=ans+str.charAt(str.length()-1)+count;
		return ans;
	}

}
