package day20;

public class Thread03 {

	public static void main(String[] args) {
		// 1~50, 51~100 합을 구하는 두개의 스레드 생성
		// thread-0 1~50 출력 후 합계 => 1초
		// thread-1 51~100 출력 후 합계 => 1ch
		// thread-0 + thread-1 => main 출력
		System.out.println("main() -> " + System.currentTimeMillis());
		
		JoinTest t = new JoinTest(1, 50);
		JoinTest t2 = new JoinTest(51, 100);
		
		t.start();
		try {
			t.join();
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println("thread 1 > total : " + t.getTotal());
		
		t2.start();
		try {
			t2.join();
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println("thread 2 > total : " + t2.getTotal());
		
		System.out.println("last total > "+ (t.getTotal()+t2.getTotal()));
		
		
		System.out.println("main end ->" + System.currentTimeMillis());
	}

}

class JoinTest extends Thread{
	
	private int start;
	private int end;
	private int total;
	
	public JoinTest(int start,int end) {
		this.start = start;
		this.end = end;
	}

	@Override
	public void run() {
		
		for(int i=start;i<=end;i++) {
			System.out.println(i+". "+getName());
			total += i;
		}
	}

	public int getStart() {
		return start;
	}

	public void setStart(int start) {
		this.start = start;
	}

	public int getEnd() {
		return end;
	}

	public void setEnd(int end) {
		this.end = end;
	}

	public int getTotal() {
		return total;
	}

	public void setTotal(int total) {
		this.total = total;
	}

	@Override
	public String toString() {
		return "JoinTest [start=" + start + ", end=" + end + ", total=" + total + "]";
	}

	
	
}
