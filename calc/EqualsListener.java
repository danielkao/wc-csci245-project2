package calc;

import java.awt.event.*;

public class EqualsListener implements ActionListener {
    private CalculatorFace cf;
    private CalcMemory memory;

    public EqualsListener(CalculatorFace cf, CalcMemory memory) {
        this.cf = cf;
        this.memory = memory;
    }

    public void actionPerformed(ActionEvent e) {
        memory.calculate();
        cf.writeToScreen(memory.getDisplay());
    }
}