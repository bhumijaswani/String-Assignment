package string_monuBhaiya;

public class Max_Frequency {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="aaabacB";
		System.out.println(max(s));

	}
	public static char max(String s) {
		int max=0;
		int arr[]= new int[52];
		for(int i=0;i<s.length();i++) {
            if(Character.isLowerCase(s.charAt(i))){
                int k=s.charAt(i)-'a'+26;
                arr[k]=arr[k]+1;
            }
            else{
                int l=s.charAt(i)-'A';
                arr[l]=arr[l]+1;
            }

		}
		for(int i=1;i<arr.length;i++) {
			if(arr[i]>arr[max]) {
				max=i;
			}
		}
		if(max<26) {
			return (char)(max+'A');
			
		}
		else {
			return (char)(max-26+'a');
		}
	}

}
