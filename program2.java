import java.util.*;
class code {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Row:");
		int row = sc.nextInt();

		for(int i=1; i<=row; i++) {
			char ch = 'a';

			for(int j=1; j<=i; j++) {
				if(i%2==1) {
					System.out.print(ch+"\t");
					ch++;
				} else {
					System.out.print("$\t");
				}   
			}
		System.out.println(" ");
		}

	}
}

