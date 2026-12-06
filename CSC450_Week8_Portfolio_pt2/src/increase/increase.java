package increase;

import variables.Variables;

public class increase implements Runnable {
	  
	  public void run() {
		  
		  while (Variables.thread_1_run == true) {
			  
			  if (Variables.lock.tryLock()) {
				  
				  try {
					  
					  while ( Variables.number < 20) {
						  
						  Variables.number = Variables.number + 1;
						  
						  System.out.println(Variables.number);
						  
					  }
					  
					  Variables.is_increase_finished = true;
					  Variables.thread_1_run = false;
					  break;
					  
				  } finally {
					  
					  Variables.lock.unlock();
					  
				  }
			  }
			  
		  }
			
	  }
	  
}