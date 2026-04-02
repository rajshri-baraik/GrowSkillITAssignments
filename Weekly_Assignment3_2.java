package weeklyAssignment;

public class Weekly_Assignment3_2 {
	
	public static int getAsciiValue(char inputCharacter) {
        return (int) inputCharacter;
    }

    public static int addFiveToAscii(int ascii) {
        return ascii + 5;
    }

    public static char convertToChar(int ascii) {
        return (char) ascii;
    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		char inputCharacter='B';
		   
	     System.out.println("Entered Character: " + inputCharacter);

	     int ascii = getAsciiValue(inputCharacter);
	     System.out.println("The ASCII value is : " + ascii);

	     int updatedAscii = addFiveToAscii(ascii);
	     System.out.println("The new ASCII values is : " + updatedAscii);

	     System.out.println("The new Character is : " + convertToChar(updatedAscii));
	}

}
