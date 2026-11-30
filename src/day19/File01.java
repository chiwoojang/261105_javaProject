package day19;

import java.io.IOException;

public class File01 {

	public static void main(String[] args) {
		// File : java.io.* => try/catch 가 필수!!
		/* I/O Stream : 단방향으로 흘러가는 상태
		 * 다양한 장치에서 독립적으로 운영
		 * 일관성있는 입출력을 유지하기 위해 사용
		 * 
		 * 문자/바이트
		 * 바이트 : 그림, 영상, 소리, 실행파일 ...
		 * 문자 : 문자 파일 등을 입출력할 때 사용
		 * 
		 * 기반/보조 스트림
		 * - 기반 : 직접 읽고 쓰는 기능을 하는 스트림 
		 * - 보조 : (읽고 쓰는 기능은 없음)부가적인 기능을 더해주는 스트림
		 * 기반 + 보조 형태로 사용
		 * */
		
		// 표준 출력(모니터 = 콘솔) 스트림
		System.out.println("기본 출력 스트림");
		
		// 표준 입력(키보드) 입력
		// 표준 바이트 단위의 스트림
		try {
			//아스키 코드 값(유니코드)
			int r = System.in.read();
			System.out.println((char)r);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}  
		

	}

}
