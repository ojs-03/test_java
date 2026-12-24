package chap18.p17;

import java.io.IOException;
import java.net.InetAddress;
import java.util.Arrays;

public class InetAddressMain {

	public static void main(String[] args) throws IOException {
		// InetAddress : IP주소 모든장보를 가지고 있는 클래스
		// 1. 도메인명으로 ip정보를 가져온다.
		InetAddress ia1 = InetAddress.getByName("www.naver.com");
		InetAddress ia2 = InetAddress.getByName("www.google.com");
		System.out.printf("%s\n", ia1.toString());
		System.out.printf("%s\n", ia2.toString());

		// 2. 자신의 컴퓨터의 ip주소를 확인하는 방법
		InetAddress ia3 = InetAddress.getLocalHost();
		System.out.printf("%s\n", ia3.toString());

		// 3. 자신의 컴퓨터로 LoopBack(로컬호스트주소 : Local host : 127.0.0.1)
		InetAddress ia4 = InetAddress.getLoopbackAddress();
		System.out.printf("%s\n", ia4.toString());

		// 4. 대표적인 회사 웹서버를 몇개 운영하고 있는지 체크
		InetAddress[] ia5 = InetAddress.getAllByName("www.google.com");
		for (InetAddress inetAddress : ia5) {
			System.out.printf("%s\n", inetAddress.toString());
		}

		// 5. InetAddress 네이버 ia1 객체를 가지고 회사 정보를 가져오는것
		byte[] byteArr = ia1.getAddress();
		System.out.printf("%s\n",Arrays.toString(byteArr));
		System.out.printf("%s\n",ia1.getHostAddress());
		System.out.printf("%s\n",ia1.getHostName());
		System.out.printf("네이버 1초동안 접근이 가능한가 %b\n",ia1.isReachable(1000));
		System.out.printf("구글 1초동안 접근이 가능한가 %b\n",ia2.isReachable(1000));
		System.out.printf("네이버 ia1.isLoopbackAddress() %b\n",ia1.isLoopbackAddress());
		System.out.printf("네이버 ia1.isMulticastAddress() %b\n",ia1.isMulticastAddress());
		
		//6. InetAddress 객체생성 => 루프백주소를 갖는 InetAddress 생성
		InetAddress ia6 = InetAddress.getByAddress(new byte[] {127,0,0,1});
		System.out.printf("로컬 ia6.isLoopbackAddress() %b\n",ia6.isLoopbackAddress());
		
		
	}
}
