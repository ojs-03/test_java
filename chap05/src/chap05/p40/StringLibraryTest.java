package chap05.p40;

public class StringLibraryTest {

	public static void main(String[] args) {
		// string 메소드 length() : 문자열길이
		String str1 = new String("hello java!");
		System.out.printf("new String(\"Hello java!\")문자열길이 = %d \n", str1.length());

		// charAt(위치) : 해당되는 위치의 값을 문자로 리턴
		String str2 = new String("Hello java!");
		char charData = str2.charAt(1);
		System.out.printf("str2.charAt(0) = %c \n", charData);

		// indexOf('j') 해당되는 위치값을 정수형으로 리턴
		String str3 = new String("Hello java!");
		int index = str3.indexOf("a", 8);
		System.out.printf("str2.charAt(0) = %d \n", index);

		// lastIndexOf('a'): 해당되는 위치값을 뒤에서부터 찾아서 정수형으로 리턴
		String str4 = new String("Hello java!");
		int index2 = str3.lastIndexOf('a');
		System.out.printf("str3.lastIndexOf('a') = %d \n", index2);

		// String.valueOf(3.4) => "3.4" 문자열 타입으로 변경해서 문자열로 리턴
		String str5 = String.valueOf(2.3);
		System.out.printf("sString.valueOf(2.3) = \"%s\" \n", str5);

		// concat(String str): 문자열끼리 서로 합쳐 문자열을 리턴한다 ex) "abc" + "def" = "abcdef"
		String str6 = new String("abc");
		String str7 = new String("def");
		String str8 = str6.concat(str7);
		System.out.printf("str6.concat(str7) = %s \n", str8);

		// getbytes() : 문자열을 byte[]로 변환
		String str9 = new String("Hello java!");
		byte[] byteArray = str9.getBytes();
		for (int i = 0; i < byteArray.length; i++) {
			System.out.printf("%5d", byteArray[i]);
		}
		System.out.println();

		// toCharArray(): 문자열을 char[]로 변환
		String str10 = new String("Hello java!");
		char[] charArray = str10.toCharArray();
		for (int i = 0; i < charArray.length; i++) {
			System.out.printf("%5c", charArray[i]);
		}

		System.out.println();

		// toLowerCase(), toUpperCase(): 문자열을 모두대문자로 변환, 소문자로 변환
		String str11 = new String("Hello java!");
		System.out.printf("대문자 %s ", str11.toLowerCase());
		System.out.printf("소문자 %s ", str11.toUpperCase());

		// replace(char oldChar, char newChar) 문자열대체
		String str12 = new String("Hello java");
		String str13 = str12.replace("java", "html");
		System.out.printf("str12.replace(\"java\", \"html\") = %s \n", str13);

		// substring(int beginIndex, int endIndex) : 문자열을 시작위치 끝위치까지 잘라서 문자열로 리턴
		String str14 = new String("Hello java");
		String str15 = str14.substring(6, 10);
		System.out.printf("str14.substring(6,10) = %s \n", str15);

		// split(String regex): 문자열을 구분자로 분리해서 문자열배열로 만듬
		String str16 = new String("Great/work/today!");
		String[] strArray = str16.split(",| | /");
		for (int i = 0; i < strArray.length; i++) {
			System.out.printf("strArray[%d] = %s \n", i, strArray[i]);
		}
		// Str.trim: 앞뒤에 빈공간이 있으면 삭제하는 기능
		String str17 = new String("        Hello Ojs      ");
		System.out.printf("***%s*** \n", str17);
		System.out.printf("***%s*** \n", str17.trim());

		
		// 객체(문자열) 비교는 '==' X , 다른방법 (equals)로 해야한다
		String str18 = new String("java");
		String str19 = new String("java");
		String str20 = "java";
		String str21 = "java";
		System.out.printf("str18 == str19 결과 %b \n", str18 == str19);
		System.out.printf("str20 == str21 결과 %b \n", str20 == str21);
		System.out.printf("str18 == str19 내용비교결과 %b \n", str18.equals(str19));
		System.out.printf("str20 == str21 내용비교결과 %b \n", str20.equals(str21));
		System.out.printf("str18 == str20 내용비교결과 %b \n", str18.equals(str20));
		
		// equalsIgnoreCase : 서로다른문자열을 대소문자 상관없이 비교
		String str22 = new String("JAVA");
		String str23 = new String("java");
		System.out.printf("str22.equals(str23) 결과 %b \n", str22.equals(str23));
		System.out.printf("str22.equalsIgnoreCase(str23) 결과 %b \n", str22.equalsIgnoreCase(str23));
		
		
		
		
	}

}
