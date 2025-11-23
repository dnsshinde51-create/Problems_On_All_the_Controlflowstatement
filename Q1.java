package switch_case;

//Accept a grade and print the remark

public class Q1 {
	
	public static void main(String[] args) {

		String grade = "A";

		switch (grade) {
		case "A":
			System.out.println("Excellent");
			break;
		case "B":
			System.out.println("Good");
			break;
		case "C":
			System.out.println("Average");
			break;
		case "D":
			System.out.println("Poor");
			break;
		case "F":
			System.out.println("Fail");
			break;
		default:
			System.out.println("Invalid Operation...!");

		}

	}

}

