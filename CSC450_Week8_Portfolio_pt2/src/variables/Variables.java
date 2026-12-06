package variables;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Variables {

	public static int number;
	public static boolean thread_1_run = true;
	public static boolean is_increase_finished = false;
	public static final Lock lock = new ReentrantLock();
	
}
