import java.util.*;
class code {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Row:");
		int row = sc.nextInt();

		char ch = 'a';	
		int num = 1;
		for(int i=1; i<=row; i++) {

			for(int j=1; j<=i; j++) {

				if(i%2==0) {
					System.out.print(ch+"\t");
					ch++;
					num++;
				} else {
					System.out.print(num+++"\t");
					ch++;
				}
			}
		System.out.println(" ");
		}
	}
}

