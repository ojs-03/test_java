package chap18.p38;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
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

			// 2. 송수화기 만든다.
			// 1) 수화기생성
			BufferedReader dis = new BufferedReader(new InputStreamReader(socket.getInputStream(), "UTF-8"));

			// 2) 송화기 , 키보드입력객체 생성
			PrintWriter dos = new PrintWriter(socket.getOutputStream(), true);
			BufferedReader keybordIn = new BufferedReader(new InputStreamReader(System.in, "UTF-8"));

			// 3. 수신스레드지정(서버에서 받은 문자를 화면에 출력)
			Thread receiver = new Thread(new Runnable() {
				@Override
				public void run() {
					try {
						String message = dis.readLine();
						while (message != null) {
							System.out.printf("\n[클라이언트상대방] %s \n", message);
							if ("exit".equalsIgnoreCase(message.trim())) {
								System.out.printf("상대방이 대화를 종료했습니다.\n");
								break;
							}
							System.out.printf("[나]");
							message = dis.readLine();
						}
					} catch (IOException e) {
						System.out.printf("클라이언트부터 수신연결실패\n");
					}
				}
			});

			// 데몬스레드, 스레드 작동
			receiver.setDaemon(true);
			receiver.start();

			// 5. 송신스레드 작업
			System.out.printf("[나]");
			String sendMessage = keybordIn.readLine();
			while (sendMessage != null) {
				dos.printf("%s\n", sendMessage);
				if ("exit".equalsIgnoreCase(sendMessage)) {
					System.out.printf("대화를 종료합니다.\n");
					break;
				}
				System.out.printf("[나]");
				sendMessage = keybordIn.readLine();
			}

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
