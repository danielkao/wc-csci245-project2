package calc;

/**
 * SetUp
 * 
 * Class to set up and start the calculator, plus
 * facilities for test-driving the calculator.
 *
 * @author Thomas VanDrunen
 * CS 245, Wheaton College
 * June 27, 2014
*/
public class SetUp {

	/**
	 * Method for initializing the calculator internals and
	 * connecting them to the calculator face.
	 * @param face The component representing the user interface of 
	 * the calculator. 
	 */
	public static void setUpCalculator(CalculatorFace face) {
		// Create ONE shared CalcMemory instance for all listeners
		CalcMemory memory = new CalcMemory();
		
		// Initialize display to show "0"
		face.writeToScreen(memory.getDisplay());

		for (int i = 0; i <= 9; i++) {
			face.addNumberActionListener(i, new NumberListener(face, memory, i));
		}

		char[] ops = {'+', '-', '*', '/'};
		for (char op : ops) {
			face.addActionListener(op, new OperationListener(face, memory, op));
		}

		face.addActionListener('C', new ClearListener(face, memory));
		face.addActionListener('.', new DecimalListener(face, memory));
		face.addActionListener('=', new EqualsListener(face, memory));
		face.addPlusMinusActionListener(new PMListener(face, memory));
	}
	
	/**
	 * This main method is for your testing of your calculator.
	 * It will *not* be used during grading. Any changes you make
	 * to this method will be ignored at grading.
	 */
	public static void main(String[] args) {
		setUpCalculator(new PlainCalculatorFace());
	}

}
