package decrease;

import variables.Variables;

public class decrease implements Runnable {
	  
	  public void run() {
		  
		  while (true) {
			  
			  if (Variables.lock.tryLock()) {
				  
				  try {
					  
					  if ( Variables.is_increase_finished = true) {
						  
						  while (Variables.number > 0) {
							  
							  Variables.number = Variables.number - 1;
							  
							  System.out.println(Variables.number);
						  }

						  
					  }
					  
					  Variables.is_increase_finished = true;
					  break;
					  
					  
				      } finally {
					  
					  Variables.lock.unlock();
					  
				  }
			  }
			  
		  }
			  
	  }
	  
}