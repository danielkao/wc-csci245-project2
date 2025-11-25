package calc;

import java.awt.event.*;

public class OperationListener implements ActionListener {
    private CalculatorFace cf;
    private CalcMemory memory;
    private char operation;

    public OperationListener(CalculatorFace cf, CalcMemory memory, char operation) {
        this.cf = cf;
        this.memory = memory;
        this.operation = operation;
    }

    public void actionPerformed(ActionEvent e) {
        memory.setOperation(operation);
        cf.writeToScreen(memory.getDisplay());
    }
}