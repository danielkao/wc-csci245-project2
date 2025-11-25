package calc;

import java.awt.event.*;

public class DecimalListener implements ActionListener {
    private CalculatorFace cf;
    private CalcMemory memory;

    public DecimalListener(CalculatorFace cf, CalcMemory memory) {
        this.cf = cf;
        this.memory = memory;
    }

    public void actionPerformed(ActionEvent e) {
        memory.addDecimal();
        cf.writeToScreen(memory.getDisplay());
    }
}