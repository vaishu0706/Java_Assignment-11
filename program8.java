import java.util.*;
class code {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Row:");
		int row = sc.nextInt();

		int num = 1;;
		for(int i=1; i<=row; i++) {

			for(int j=1; j<=i; j++) {

				if(j%2==0) {
					num+=2;
					System.out.print((char)(96+num)+"\t");
					//num++;
					

				} else {
					System.out.print(j+"\t");
			
				}
		}
		System.out.println(" ");
		}

	}

}

