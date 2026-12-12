package mainApp.interpretors;

public abstract interface InterpretorTDC {

    public void mouseMovement(int x, int y);
    public void handleClick(int x, int y);
    public void doGameTick();
    public void triggerHeldInput(int key);
}
