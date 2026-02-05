package string_monuBhaiya;

public class ReverseWords {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="   the sky    is blue     ";
		str=str.trim();
		String arr[]= str.split("\s+");
		String ans="";
		for(int i=arr.length-1;i>=0;i--) {
			ans=ans+arr[i]+" ";
		}
		System.out.println(ans.trim());

	}

}
