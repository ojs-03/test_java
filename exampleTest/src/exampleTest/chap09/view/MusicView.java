package exampleTest.chap09.view;

import java.util.List;
import java.util.Scanner;

import exampleTest.chap09.controller.MusicController;
import exampleTest.chap09.model.Music;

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
			System.out
			    .printf("1.마지막위치 곡추가\n2.첫위치에서 곡추가\n3.전체곡 목록출력\n4.노래검색" + "\n5.노래삭제\n6.노래수정\n7.오름차순정렬\n8.내림차순정렬\n9.종료\n->");
			int no = Integer.parseInt(scan.nextLine());
			switch (no) {
			case 1:
				insertLastMusic();
				break;
			case 2:
				insertFirstMusic();
				break;
			case 3:
				printAllMusic();
				break;
			case 4:
				findTitleMusic();
				break;
			case 5:
				deleteTitleMusic();
				break;
			case 6:
				modifyTitleMusic();
				break;
			case 7:
				ascendingTitleMusic();
				break;
			case 8:
				decendingSingerMusic();
				break;
			case 9:
				exitFlag = true;
				if (scan != null) {
					scan.close();
				}
				break;
			default:
				System.out.println("올바른번호를 선택해주세요\n");
				break;
			}
		}
	}

	// 1.마지막위치 곡추가(노래제목,가수입력)
	private void insertLastMusic() {
		System.out.print("title:");
		String title = scan.nextLine();
		System.out.print("singer:");
		String singer = scan.nextLine();
		mc.insertLastMusic(title, singer);
	}

	// 2.첫위치에서 곡추가
	private void insertFirstMusic() {
		System.out.print("title:");
		String title = scan.nextLine();
		System.out.print("singer:");
		String singer = scan.nextLine();
		mc.insertFirstMusic(title, singer);
	}

	// 3.전체곡 목록출력
	private void printAllMusic() {
		List<Music> ls = mc.getLs();
		for (Music music : ls) {
			System.out.println(music.toString());
		}
	}

	// 4.노래검색
	private void findTitleMusic() {
		System.out.print("찾을노래제목 =>");
		String title = scan.nextLine();
		List<Music> findMusicList = mc.findTitleMusic(title);

		if (findMusicList == null) {
			System.out.println("곡 검색오류, 찾는곡이 없음");
			return;
		}
		for (Music music : findMusicList) {
			System.out.println(music.toString());
		}

	}

	// 5. 노래삭제
	private void deleteTitleMusic() {
		System.out.println("삭제할노래제목 =>");
		String title = scan.nextLine();
		String returnMessage = mc.deleteTitleMusic(title);
		System.out.println(returnMessage);
	}

	// 6.노래수정
	private void modifyTitleMusic() {
		System.out.println("수정할노래제목 =>");
		String title = scan.nextLine();
		System.out.println("추가할노래제목 =>");
		String modifyTitle = scan.nextLine();
		String message = mc.modifyTitleMusic(title, modifyTitle);
		System.out.println(message);
	}

	// 7. 곡명 오름차순 정렬
	private void ascendingTitleMusic() {
		List<Music> ls = mc.ascendingTitleMusic();
		for (Music music : ls) {
			System.out.println(music.toString());
		}
	}

	// 8. 가수명내림차순정렬
	private void decendingSingerMusic() {
		List<Music> ls = mc.decendingSingerMusic();
		for (Music music : ls) {
			System.out.println(music.toString());
		}
	}

}
