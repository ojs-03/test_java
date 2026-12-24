package chap18.p41;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class ServerSocketMain {

	public static void main(String[] args) throws IOException {
		ServerSocket serverSocket = null;
		Socket socket = null;
		BufferedOutputStream bos = null;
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

			// 4-1 파일명을 읽는다
			String receiveFileName = dis.readUTF();
			System.out.printf("클라이언로 파일명 수신: %s\n", receiveFileName);

			// 4-2 서버에 받은 파일명으로 파일을 생성, 파일내용을 저장할수 있도록
			File file = new File("src/chap18/p41/file_server/" + receiveFileName);

			// 4-3 해당되는 파일을 outputStream(byte단위로 저장), writer: char단위로 저장
			bos = new BufferedOutputStream(new FileOutputStream(file));

			// 5. 읽어온 데이터를 파일에 저장한다
			byte[] data = new byte[2048];
			int length = dis.readInt();
			while (length != -1) {
				// 데이터만큼 사이즈를 읽는다
				dis.read(data, 0, length);
				// 데이터를 사이즈만큼 저장한다
				bos.write(data, 0, length);
				bos.flush();
				length = dis.readInt();
			}

			System.out.printf("클라이언트받은 파일수신완료");

			// 6. 클라이언트에게 파일전송완료 보냄
			dos.writeUTF("파일전송완료");
			dos.flush();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (serverSocket != null) {
				serverSocket.close();
			}
			if (socket != null) {
				socket.close();
			}
			if (bos != null) {
				bos.close();
			}
		}
		System.out.println("서버프로그램종료");
	}

}
