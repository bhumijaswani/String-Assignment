package string_monuBhaiya;

public class Compression2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str= "aaabbccdsaa";
		System.out.println(rightCompress(str));

	}
	public static String compress(String str) {
		int arr[]= new int[52];
		String ans="";
		for(int i=0;i<str.length();i++) {
			if(Character.isUpperCase(str.charAt(i))) {
				int k=str.charAt(i)-'A';
				arr[k]=arr[k]+1;
			}
			else {
				int k= str.charAt(i)-'a'+26;
				arr[k]=arr[k]+1;		
			}
		}
		for(int j=0;j<arr.length;j++) {
			if(arr[j]!=0) {
				if(arr[j]>1) {
					if(j<26) {
						char ch=(char)('A'+j);
						ans=ans+ch+arr[j];			
					}
					else {
						char ch=(char)('a'+j-26);
						ans=ans+ch+arr[j];			
					}
				}
				else {
					if(j<26) {
						char ch=(char)('A'+j);
						ans=ans+ch;			
					}
					else {
						char ch=(char)('a'+j-26);
						ans=ans+ch;			
					}			
				}
			}
		}
		return ans;
	}
	public static String rightCompress(String str) {
		String ans="";
		int count=1;
		for(int i=1;i<str.length();i++) {
			if(str.charAt(i)==str.charAt(i-1)) {
				count=count+1;
			}
			else {
				if(count>1) {
					ans=ans+str.charAt(i-1)+count;
				}
				else {
					ans=ans+str.charAt(i-1);
				}
				count=1;
			}
		}
		if(count>1) {
			ans=ans+str.charAt(str.length()-1)+count;
		}
		else {
			ans=ans+str.charAt(str.length()-1);
		}
		return ans;
	}
	

}
