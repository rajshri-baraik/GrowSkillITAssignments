package weeklyAssignment;

public class Weekly_Assignment4_1 {
	
	
	//1.Print Fibonacci series up to n terms  

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/*Q1  Print Fibonacci series up to n terms

`		2.Stop printing using break if any number in the series becomes greater than 100 
		 */
		
		int n=7;
	     int first=0;
	     int second = 1;
	     for(int i=0; i<n;i++) {
	    	 
	    	 if(first > 100)
	    		 break;
	    	 
	    	
	    	 System.out.print(first + " ");
	    	 
	    	 int next=first+second;
	    	 first=second;
	    	 second=next;
	    	 
		}
	}
}
