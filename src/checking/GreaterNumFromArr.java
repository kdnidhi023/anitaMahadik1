package checking;

public class GreaterNumFromArr {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int max=0;
		int abc[][]= {{2,4,5},{3,4,7},{1,2,9}};
		for (int i=0;i<3;i++)
		{
			for(int j=0;j<3;j++)
			{
				if(abc[i][j]>max)
				{
					max=abc[i][j];
				}
			}
		}
		System.out.println(max);
System.out.print(" This line is new in");
	}

}
