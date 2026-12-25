package string;

public class StringLength {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		String s="ramya";
//		System.out.println(s.length());
//		for(int i=0;i<s.length();i++) {
//			System.out.println(s.charAt(i));
//		}
//		System.out.println(s.indexOf("mya"));
		
		
  		  String s="Java,Python,SQL";
		  String arr[]=s.split(",");
		 for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
		 }
//				String s1=new String("Java");
//				String s2=new String("java");
//				System.out.println(s1==s2);//it will check if both refer the same are not
//				System.out.println(s1.equals(s2));

	}

}
