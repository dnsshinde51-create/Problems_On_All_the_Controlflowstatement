package loops;

// count how many digits are in a number using a while loop

public class Q9 {
	
	public static void main(String[] args) {
		
		long num = 34231L;
		int count = 0;
		
		while (num != 0) {
			num /= 10;
			count++;
			
		}
		System.out.println(count);
		

	}

}
