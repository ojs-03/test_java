package exampleTest.chap09.controller;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import exampleTest.chap09.model.Music;

public class MusicController {
	// 멤변
	private List<Music> ls;

	// 생성자
	public MusicController() {
		this.ls = new ArrayList<Music>();
	}

	// 멤함
	// 3. 전체곡 목록 출력
	public List<Music> getLs() {
		return ls;
	}

	// 멤함(연산)
	// 1.마지막위치 곡추가(노래제목,가수입력)
	public void insertLastMusic(String title, String singer) {
		if (title == null || singer == null || title.trim().length() == 0 || singer.trim().length() == 0) {
			System.out.println("노래제목과 가수를 올바르게 입력");
			return;
		}
		Music music = new Music(title, singer);

		for (Music music_ : ls) {
			if (music_.equals(music) == true) {
				System.out.println("노래제목과 가수가 중복된 데이터가 있음");
				return;
			}
		}
		ls.add(music);
		System.out.println("입력성공");
	}

	// 2. 첫위치 곡추가
	public void insertFirstMusic(String title, String singer) {
		if (title == null || singer == null || title.trim().length() == 0 || singer.trim().length() == 0) {
			System.out.println("노래제목과 가수를 올바르게 입력");
			return;
		}
		Music music = new Music(title, singer);

		for (Music music_ : ls) {
			if (music_.equals(music) == true) {
				System.out.println("노래제목과 가수가 중복된 데이터가 있음");
				return;
			}
		}
		// 제일앞에추가
		ls.add(0, music);
		System.out.println("입력성공");
	}

	// 4. 노래검색
	public List<Music> findTitleMusic(String title) {
		if (title == null || title.trim().length() == 0) {
			return null;
		}
		List<Music> findMusicList = new ArrayList<Music>();
		boolean findFlag = false;
		for (Music music : ls) {
			if (music.getTitle().equals(title)) {
				findMusicList.add(music);
				findFlag = true;
			}
		}
		//찾은 곡이 없으면 null리턴
		if (findFlag == false) {
			return null;
		}
		return findMusicList;
	}

	// 5. 노래삭제
	public String deleteTitleMusic(String title) {
		if (title == null || title.trim().length() == 0) {
			return new String("삭제할 곡을 잘못 입력했음");
		}
		for (Music music : ls) {
			if (music.getTitle().equals(title)) {
				ls.remove(music);
				return String.format("%s 노래를 삭제했습니다", title);
			}
		}
		return "삭제할 노래제목이 보이지 않습니다";
	}

	// 6. 곡수정
	public String modifyTitleMusic(String title, String modifyTitle) {
		if (modifyTitle == null || modifyTitle.trim().length() == 0) {
			return new String("수정,추가 할 노래제목을 잘못 입력했음");
		}
		for (Music music : ls) {
			if (music.getTitle().equals(title)) {
				music.setTitle(modifyTitle);
				return String.format("%s를 %s로 수정완료했습니다", title, modifyTitle);
			}
		}

		return String.format("%s곡을 찾지 못했습니다.", title);
	}

	// 7. 곡명 오름차순 정렬
	public List<Music> ascendingTitleMusic() {
		// List에서 정렬할려면, 해당된 클래스 CompareTo 오버라이딩
		// 현재 오름차순 정렬 (1차정렬 곡명, 2차정렬 가수)
		Collections.sort(ls);
		// 곡명 오름차순
		int rank = 0;
		for (Music music : ls) {
			music.setRank(++rank);
		}
		return ls;
	}

	// 8. 가수명 내림차순 정렬
	public List<Music> decendingSingerMusic() {
		Collections.sort(ls, new Comparator<Music>() {

			@Override
			public int compare(Music m1, Music m2) {
				int result = m2.getSinger().compareTo(m1.getSinger());
				if (result != 0) {
					return result;
				}
				return m2.getTitle().compareTo(m1.getTitle());
			}
		});
		return ls;
	}

}
