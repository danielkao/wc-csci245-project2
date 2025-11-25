package calc;

import java.awt.event.*;

public class ClearListener implements ActionListener {
    private CalculatorFace cf;
    private CalcMemory memory;

    public ClearListener(CalculatorFace cf, CalcMemory memory) {
        this.cf = cf;
        this.memory = memory;
    }

    public void actionPerformed(ActionEvent e) {
        memory.clear();
        cf.writeToScreen(memory.getDisplay());
    }
}