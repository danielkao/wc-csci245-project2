package calc;

import java.awt.event.*;

public class PMListener implements ActionListener {
    private CalculatorFace cf;
    private CalcMemory memory;

    public PMListener(CalculatorFace cf, CalcMemory memory) {
        this.cf = cf;
        this.memory = memory;
    }

    public void actionPerformed(ActionEvent e) {
        memory.toggleSign();
        cf.writeToScreen(memory.getDisplay());
    }
}