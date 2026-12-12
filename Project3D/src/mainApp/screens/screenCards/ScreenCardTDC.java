package mainApp.screens.screenCards;

import mainApp.interpretors.InterpretorTDC;
import mainApp.screens.screenStacks.ScreenStackTDC;
import mainApp.screens.ScreenTDC;

public abstract class ScreenCardTDC extends ScreenTDC {

    InterpretorTDC interpretor = null;

    protected ScreenStackTDC screenStack;

    public InterpretorTDC getInterpretor(){
        return interpretor;
    }
}
