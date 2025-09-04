package checking;

public class PatternPrint {

	public static void main(String[] args) {
		/*int k = 1;
			for (int i = 5; i >=0; i--) {
			for (int j = 1; j <= 4 - i; j++) {
				System.out.print("*");
				//k++;
			}
			System.out.println("\t");
		}*/
		int k=3;
		for(int i=1;i<5;i++)
		{
			for(int j=1;j<=i;j++)
			{
				System.out.print(k);
				System.out.print(" ");

				k=k+3;
						}
			System.out.println("\t");

		}

	}

	}
