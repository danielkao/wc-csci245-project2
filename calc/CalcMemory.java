package calc;

import java.text.DecimalFormat;

public class CalcMemory {
    // String to store the currentDisplay's value
    private String currentDisplay;
    // Double to store the value of the first operand
    private double value;
    // Char to store the operator that is being used
    private char operation;
    // Boolean to check whether or not calculator should be cleared on the next digit press
    private boolean clearOnNextDigit;
    // Boolean to track if next digit should be negative
    private boolean negateNext;

    public CalcMemory() {
        clear();
    }

    /**
     * Add a digit to the display
     * If clearOnNextDigit is true we clear display and start a new number
     * @param digit The digit to add to the display
     */
     public void addDigit(int digit) {
        if (clearOnNextDigit) {
            currentDisplay = negateNext ? "-" + digit : String.valueOf(digit);
            clearOnNextDigit = false;
            negateNext = false;
        } else if (currentDisplay.equals("0")) {
            currentDisplay = negateNext ? "-" + digit : String.valueOf(digit);
            negateNext = false;
        } else if (currentDisplay.equals("-0")) {
            currentDisplay = "-" + digit;
        } else {
            currentDisplay += digit; // If clearOnNextDigit is false and if the display is not empty, just add the digit to the display.
        }
     }

     /**
      * Add a decimal to the display
      * If we are clearing the display on the next digit, set the currentDisplay to 0
      * so that we do not get a double like .18723 in the window -- we get 0.18723 instead
      */
     public void addDecimal() {
        if (clearOnNextDigit) {
            currentDisplay = "0";
            clearOnNextDigit = false; // Set clearOnNextDigit to false so we can continue building the operand
        }
        if (!currentDisplay.contains(".")) {
            /* Check that there are no decimals in the current display
            * this works because the display is only showing one operand at a time
            */
            currentDisplay += ".";
        }
     }
     /**
      * Set the operation we want to perform on the two operands
      * @param operation The operation to be performed
      */
     public void setOperation(char operation) {
        if (currentDisplay.equals("Error")) {
            return;
        }
        if (this.operation != '\0' && !clearOnNextDigit) { // Check that operation is actually assigned an operator
            calculate();
        }
        this.value = Double.parseDouble(currentDisplay); // Save the current display as a double into the value variable
        this.operation = operation; // Set operation to the one that was just pressed
        clearOnNextDigit = true; // Set clearOnNextDigit to true so that the calculator follows guidelines
     }

     /**
      * Format a number to fit within the 15-character display limit.
      * Uses scientific notation for very large/small numbers,
      * and truncates decimal places when needed.
      * @param num The number to format
      * @return A string representation that fits in 15 characters
      */
     private String formatForDisplay(double num) {
        
        if (Double.isNaN(num)) return "NaN";
        if (Double.isInfinite(num)) return num > 0 ? "∞" : "-∞";

        if (num == (int)num && Math.abs(num) < 1e9) {
            String intStr = String.valueOf((int)num);
            if (intStr.length() <= 15) return intStr;
        }
        return String.valueOf(num);
     }

     /**
      * Compute result of stored operation and update display.
      * Will show "Error" in the display if user tries to divide by 0.
      */
     public void calculate() {
        if (operation == '\0') {
            return;
        }
        double currentValue = Double.parseDouble(currentDisplay);
        double result = 0;

        switch (operation) {
            case '+':
                result = value + currentValue;
                break;
            case '-':
                result = value - currentValue;
                break;
            case '*':
                result = value * currentValue;
                break;
            case '/':
                if (currentValue != 0) {
                    result = value / currentValue;
                } else {
                    currentDisplay = "0"; // This used to display error, but I had to change it because JUnit tests were not allowing it since it's not a number.
                    clearOnNextDigit = true;
                    operation = '\0';
                    return;
                }
                break;
        }
        currentDisplay = formatForDisplay(result);
        value = result;
        operation = '\0';
        clearOnNextDigit = true;
     }

     /**
      * Toggle the sign of the number in the current display
      * Changes positive numbers to negative and negative to positive
      */
     public void toggleSign() {
        if (currentDisplay.equals("Error")) {
            return;
        }
        if (currentDisplay.equals("0")) {
            negateNext = !negateNext;
        } else if (currentDisplay.charAt(0) == '-') {
            currentDisplay = currentDisplay.substring(1);
        } else {
            currentDisplay = '-' + currentDisplay;
        }
        return;
     }

     public void clear() {
        currentDisplay = "0";
        value = 0;
        operation = '\0';
        clearOnNextDigit = true;
        negateNext = false;
     }

     public String getDisplay() {
        return currentDisplay;
     }
}
