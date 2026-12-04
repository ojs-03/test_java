package chap05.p24;

public class NonSqureMatirx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int intArray[][] = new int[][]{{1,2},{3,4,5,6},{7,8,9}};
		
		for (int i = 0; i < intArray.length; i++) {
			System.out.printf("★★★%d행★★★\n",i);
			for (int j = 0; j < intArray[i].length; j++) {
				System.out.printf("intArray[%d][%d] = %d \n",i,j,intArray[i][j]);
			}
		}
	}

}
