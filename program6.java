import java.util.*;
class code {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Row:");
		int row = sc.nextInt();

		char ch = 'A';
		for(int i=1; i<=row; i++) {

			int num = 1;
			for(int j=1; j<=i; j++) {
				if(i%2==1) {
					System.out.print(num+++"\t");
					ch++;
				} else {
					System.out.print(ch+++"\t");
				}
			}
		System.out.println(" ");
		}

	}

}

