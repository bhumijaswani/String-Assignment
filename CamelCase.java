package string_monuBhaiya;

public class CamelCase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="IAmACompetitiveProgrammer";
		readThis(str,"");

	}
	public static void readThis(String str,String ans){ 
		if(str.length()==0) {
			System.out.println(ans);
			return;
		}
		if(Character.isUpperCase(str.charAt(0)) && ans.length()>0) {
			System.out.println(ans);
			readThis(str.substring(1),""+str.charAt(0));
		}
		else {
			readThis(str.substring(1),ans+str.charAt(0));
		}		
		
	}

}
