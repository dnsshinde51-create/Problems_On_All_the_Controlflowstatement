package switch_case;

public class Q2 {
	
	public static void main(String[] args) {

		String signal = "red";

		switch (signal) {
		case "red":
			System.out.println("STOP...!");
			break;
		case "yellow":
			System.out.println("READY...!");
			break;
		case "green":
			System.out.println("GO...!");
			break;
		default:
			System.out.println("Invalid Signal....!");
		}
	}


}
