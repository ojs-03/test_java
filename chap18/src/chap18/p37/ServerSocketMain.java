package chap18.p37;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;

public class ServerSocketMain {

	public static void main(String[] args) throws IOException {
		ServerSocket serverSocket = null;
		Socket socket = null;
		// 1. 서버 소켓(전화기) 만든다 : 누구든지 서버가 허용한 포트번호인 클라이언트와 대화가능한 전화기
		System.out.printf("<<서버>>\n");
		try {
			serverSocket = new ServerSocket(10000);
			System.out.printf("클라이언트와 접속성공 접속대기\n");

			// 2. 클라이언트전용 서버 소켓 : accept(): 대화를 접속할때 무한대기, 접속요청이 수락되면 소켓생성(연결)
			socket = serverSocket.accept();
			System.out.printf("클라이언트 연결수락\n");
			System.out.printf("클라이언트주소 : %s, 포트번호 : %d\n", socket.getInetAddress(), socket.getPort());

			// 3. 클라이언트 전용서버소켓에 송수화기 만든다.
			// 수화기(네트워크 속도 차이 => 버퍼링 설치된 수화기)
			DataInputStream dis = new DataInputStream(new BufferedInputStream(socket.getInputStream()));
			// 송화기 (네트워크 속도 차이 => 버퍼링 설치된 송화기)
			DataOutputStream dos = new DataOutputStream(new BufferedOutputStream(socket.getOutputStream()));

			// 4. 대화를 나누는 프로토콜(1)송신자: 안녕, 2) 서버수신자: 받음, 3)수신자: 어서오세요, 4) 송신자: 받음)
			// 2) 서버 수신자 받음
			String message = dis.readUTF();
			System.out.println(message);
			// 3) 서버 수신자: 어서오세요
			dos.writeUTF("어서오세요");
			dos.flush(); // 바로 보내는 기능

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (serverSocket != null) {
				serverSocket.close();
			}
			if (socket != null) {
				socket.close();
			}
		}

	}

}
