package Main;

import increase.increase;
import decrease.decrease;

public class Main extends Thread {
	
	public static int number = 0;

	public static void main(String[] args) {
		
		//First thread for increaseing number
		increase thread_1_object = new increase();
		Thread thread_1_thread = new Thread(thread_1_object);
		thread_1_thread.start();
		
		
		//second thread for decreasing number
		decrease thread_2_object = new decrease();
		Thread thread_2_thread = new Thread(thread_2_object);
		thread_2_thread.start();

	}
	
}
