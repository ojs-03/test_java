package exampleTest.chap09.model;

import java.util.Objects;

public class Music implements Comparable<Music> {
	// 멤변(인멤,정멤,(인상수,정상수:명시적초기값)
	private String title;
	private String singer;
	private int rank;

	// 생성자(디생,매생,this통합,부모생성자책임), (static블럭)
	public Music() {
		this(null, null);
	}

	public Music(String title, String singer) {
		super();
		this.title = title;
		this.singer = singer;
	}

	// 멤함(인멤함,정멤함,추함,연산,겟터,셋터,오버라이딩(equals,hashcode,toString))
	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getSinger() {
		return singer;
	}

	public void setSinger(String singer) {
		this.singer = singer;
	}

	public int getRank() {
		return rank;
	}

	public void setRank(int rank) {
		this.rank = rank;
	}

	@Override
	public int hashCode() {
		// TODO Auto-generated method stub
		return Objects.hash(this.singer, title);
	}

	@Override
	public boolean equals(Object obj) {
		if (!(obj instanceof Music)) {
			return false;
		}
		Music music = (Music) obj;
		return this.singer.equals(music.singer) && this.title.equals(music.title);

	}

	@Override
	public int compareTo(Music m) {
		// 1차 정렬(음수,0,양수)
		int result = this.title.compareTo(m.title);
		if (result != 0) {
			return result;
		}
		// 2차 정렬
		return this.singer.compareTo(m.singer);
	}

	@Override
	public String toString() {
		return "[" + title + "," + singer + "," + rank + "]";
	}

	

}
