package day20;

public class Thread02 {

	public static void main(String[] args) {
		// Runnable 구현
		System.out.println("main () > "+Thread.currentThread().getName());
		
		MyThread2 th = new MyThread2();
		// interface 구현한 스레드 객체는 Thread 실제 객체가 없어서
		// 실행이 안 됨.
		// Thread 객체를 만들어서 넣어줘야 함.
		Thread t = new Thread(th);
		t.start();
		
		try {
			t.join();
			Thread.sleep(1000); // 1초 = 1000
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		// t 스레드에서 실행된 결과에 따라 t2에 객체의 값에 반영
		// join() : 스레드가 실행을 마칠때까지 다른 스레드를 대기 상태로 만듬
		
		// sleep() : 일정 시간동안 스레드를 중지하고 대기 상태를 만듬
		
		Thread t2 = new Thread(new MyThread2());
		t2.start();
		try {
			t2.join();
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println("main end!!");
	}

}

class MyThread2 implements Runnable{

	@Override
	public void run() {
		// 1~2000 반복
		for(int i=1;i<=2000;i++) {
			System.out.println(i+". thread > " + Thread.currentThread().getName());			
		}
	}
	
}
