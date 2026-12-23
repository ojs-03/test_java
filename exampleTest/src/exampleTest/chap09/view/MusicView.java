package exampleTest.chap09.view;

import java.util.Scanner;

import exampleTest.chap09.contoller.MusicController;

public class MusicView {
	private MusicController mc;
	private Scanner scan;

	public MusicView() {
		mc = new MusicController();
		scan = new Scanner(System.in);
	}

	public void musicMenu() {
		boolean exitFlag = false;
		while (!exitFlag) {
			System.out.printf("1.마지막위치 곡추가\n2.첫위치에서 곡추가\n3.전체곡 목록출력\n4.노래검색"
					+ "\n5.노래수정\n6.오름차순정렬\n7.내림차순정렬\n8.종료\n->");
			int no = Integer.parseInt(scan.nextLine());
			switch (no) {
			case 1:
				System.out.printf("1.마지막위치 곡추가\n");
				break;
			case 2:
				System.out.printf("2.첫위치에서 곡추가\n");
				break;
			case 3:
				System.out.printf("3.전체곡 목록출력\n");
				break;
			case 4:
				System.out.printf("4.노래검색\n");
				break;
			case 5:
				System.out.printf("5.노래수정\n");
				break;
			case 6:
				System.out.printf("6.오름차순정렬\n");
				break;
			case 7:
				System.out.printf("7.내림차순정렬\n");
				break;
			case 8:
				exitFlag = true;
				if (scan != null) {
					scan.close();
				}
				break;
			default:
				break;
			}
		}
	}

}
