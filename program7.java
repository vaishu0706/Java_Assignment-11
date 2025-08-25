import java.util.*;
class code {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Row:");
		int row = sc.nextInt();

		char ch = 'a';
		for(int i=1; i<=row; i++) {

			int num = i;
			for(int j=1; j<=i; j++) {
				if(j%2==0) {
				System.out.print(ch+++"\t");
			} else {
			       System.out.print(num+"\t");
		        }
	 	}		
		System.out.println(" ");
		}
	}
}

