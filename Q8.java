package switch_case;

//Accepts user choice and print start ready stop

public class Q8 {

	public static void main(String[] args) {

		int choice = 3;

		switch (choice) {
		case 1:
			System.out.println("Start");
			break;
		case 2:
			System.out.println("Ready");
			break;
		case 3:
			System.out.println("stop");
			break;
		default:
			System.out.println("Invalid Signal");
		}

	}

}
