import java.util.*;
class code {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Row:");
		int row = sc.nextInt();

		int ch = 66+(row-1);
		for(int i=1; i<=row; i++) {

			for(int j=1; j<=i; j++) {
			System.out.print((char)ch+++"\t");
			
			}
		System.out.println(" ");
		}

	}

}

