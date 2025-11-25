package calc;

import java.awt.event.*;

public class NumberListener implements ActionListener {
    private CalculatorFace cf;
    private CalcMemory memory;
    private int value;

    public NumberListener(CalculatorFace cf, CalcMemory memory, int value) {
        this.cf = cf;
        this.memory = memory;
        this.value = value;
    }

    public void actionPerformed(ActionEvent e) {
        memory.addDigit(value);
        cf.writeToScreen(memory.getDisplay());
    }
}