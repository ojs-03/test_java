package chap05.p20;

public class TwoDimentionArray {

	public static void main(String[] args) {
		// new int[]{1,2,3}
		// 2차원배열선언방식 1번, 2번은 같다.
		
		// 1번선언방식
//		int[][] intArray = new int[][] {{1,2,3},{4,5,6}};
		
		// 2번선언방식
		int[][] ia = new int[2][];
		ia[0] = new int[] {1,2,3};
		ia[1] = new int[] {4,5,6};
		
		
	}

}
