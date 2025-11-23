package switch_case;

//Accept a number and print the star pattern type 

public class Q7 {

	public static void main(String[] args) {

		int num = 4;

		switch (num) {
		case 1:
			System.out.println("Its a star pattern");
			break;
		case 2:
			System.out.println("Its a slid Sqaure");
			break;
		case 3:
			System.out.println("its Inverted triangle");
			break;
		case 4:
			System.out.println("its a Pyramid");
			break;
		default:
			System.out.println("invalid pattern");
		}
	}

}
