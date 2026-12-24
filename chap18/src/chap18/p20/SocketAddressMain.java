package chap18.p20;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;

public class SocketAddressMain {

	public static void main(String[] args) throws UnknownHostException {
		// 1. www.naver.com 도메인명으로 InetAddress 객체 생성
		InetAddress ia1 = InetAddress.getByName("www.naver.com");

		// 2. 포트번호 부여: 2000 (0~1021 X)
		int port = 2000;

		// 3. InetAdree + Port => InetSocketAddress 생성
		InetSocketAddress isa1 = new InetSocketAddress(ia1, port);
		InetSocketAddress isa2 = new InetSocketAddress(2000);
		InetSocketAddress isa3 = new InetSocketAddress("www.naver.com", 3000);

		System.out.printf("%s\n", isa1.toString());
		System.out.printf("%s\n", isa2.toString());
		System.out.printf("%s\n", isa3.toString());

		// 4. InetSocketAddress 객체로 도메인, 주소, 포트번호 , 가져올수 있나
		// www.naver.com/223.130.192.247:3000 => isa3
		System.out.printf("isa3.getAddress() => %s\n", isa3.getAddress());
		System.out.printf("isa3.getHostName() => %s\n", isa3.getHostName());
		System.out.printf("isa3.getPort() => %s\n", isa3.getPort());
		
		
	}

}
