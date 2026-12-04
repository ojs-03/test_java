package chap05.p23;

public class NonSqureMatirx {

	public static void main(String[] args) {
		//  정방행열 : [][]  / 비정방행열 [0][2],[1][3]
		int[][] ia = new int[][] {{1,2},{3,4,5}};
		
		//0행 0~1
		System.out.println("***0행***");
		
		for (int j = 0; j < ia[0].length; j++) {
			System.out.printf("ia[0][%d] = %d \n",j ,ia[0][j]);
		}
		
		
		//1행 0~2
		System.out.println("***1행***");

		for (int j = 0; j < ia[1].length; j++) {
			System.out.printf("ia[1][%d] = %d \n",j ,ia[1][j]);
		}
		
		System.out.println();
		
		// for문
		for (int i = 0; i < ia.length; i++) {
			System.out.printf("★★★%d행★★★ \n",i);
			
			for (int j = 0; j < ia[i].length; j++) {
				System.out.printf("ia[%d][%d] = %d \n",i, j ,ia[i][j]);
			}
		}

	}

}
