package day19;

import java.io.File;

public class File04 {

	public static void main(String[] args) {
		// File 객체 : 경로+파일이름+확장자+내용
		// D:\\AIWeb_261102_jjh\\java_workspace
		// 파일 구분자 : 운영추제마다 다름 /, \ , \\ (윈도우, 맥, 리눅스, Unix)
		// File.separator : 파일 구분자 자동 생성 매서드
		
		File file = new File("D:\\AIWeb_261102_jjh\\java_workspace");  //경로를 다 줘야 함
		
		File file2 = new File(file,File.separator+"javaProject\\word.txt");  // 여러 경로를 거처 1개의 파일을 만들 수 있음.
		
		System.out.println(file2.getName()); // 파일명.확장자
		System.out.println(file2.getPath()); // 경로 + 파일명.확장자
		System.out.println(file2.getParent()); // 경로만
		

	}

}
