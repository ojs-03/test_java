package chap18.p37;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Scanner;

public class ClientSocketMain {

	public static void main(String[] args) throws IOException {
		Socket socket = null;
		// 1. 클라이언트 소켓(전화기) 만든다 : 한명만 통화할수 있는 전화기
		System.out.printf("<<클라이언트>>\n");
		try {
			socket = new Socket("192.168.0.92", 10000);
			System.out.printf("상대방서버와 접속 성공\n");
			System.out.printf("서버주소 : %s, 포트번호 : %d\n", socket.getInetAddress(), socket.getPort());
			// 2. 송수화기 만든다.
			// 수화기(네트워크 속도 차이 => 버퍼링 설치된 수화기)
			DataInputStream dis = new DataInputStream(new BufferedInputStream(socket.getInputStream()));
			// 송화기 (네트워크 속도 차이 => 버퍼링 설치된 송화기)
			DataOutputStream dos = new DataOutputStream(new BufferedOutputStream(socket.getOutputStream()));

			// 3. 대화를 나누는 프로토콜(1. 송신자: 안녕, 2. 수신자: 받음, 3. 수신자: 어서오세요, 4. 송신자: 받음)
			// 1. 송신자:안녕하세요 System.out.println(); : 1024바이트 모여서 감
			dos.writeUTF("안녕하세요 테스트");
			dos.flush(); // 바로 보내는 기능
			//4. 송신자 받음 readUTF() : 읽을때까지 무한대기
			String message = dis.readUTF();
			
			System.out.println(message);
			
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (socket != null) {
				socket.close();
			}
		}

	}

}
