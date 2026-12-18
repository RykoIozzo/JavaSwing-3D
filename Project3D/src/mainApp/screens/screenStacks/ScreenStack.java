package mainApp.screens.screenStacks;

import mainApp.GameEngine;
import mainApp.frames.AspectFrame;
import mainApp.frames.TestBox;
import mainApp.listeners.ScreenStackListener;
import mainApp.screens.screenCards.GameScreen;
import mainApp.screens.screenCards.ScreenCardTDC;
import mainApp.windows.EyeWindow;
import mainApp.windows.WindowTDC;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.HashMap;

public class ScreenStack extends ScreenStackTDC {
    HashMap<String, ScreenCardTDC> screenMap = new HashMap<String, ScreenCardTDC>();
    ScreenCardTDC currentScreen;

    //Base Components
    JLayeredPane layeredPane = new JLayeredPane();
    JPanel screenStack = new JPanel(new CardLayout()); ;

    //Input
    ScreenStackListener listener;

    TestBox box = new TestBox();
    TestBox box2 = new TestBox();

    @Override
    public void paintComponent(Graphics g) {
        screenStack.setBounds(0,0,this.getWidth(), this.getHeight());
        currentScreen.setBounds(0 ,0, this.getWidth(), this.getHeight());
        box.setBounds(0,0,this.getWidth(),this.getHeight()-100);
        box2.setBounds(0,this.getHeight()-100,this.getWidth(),100);
    }

    public ScreenStack(){
        super();
        this.setPreferredSize(new Dimension(AspectFrame.PROGRAM_WIDTH, AspectFrame.PROGRAM_HEIGHT));
        this.addListeners();
        this.setupKeyBinds();

        addGame();
        layeredPane.add(screenStack, JLayeredPane.DEFAULT_LAYER);
        layeredPane.add(box, JLayeredPane.MODAL_LAYER);
        layeredPane.add(box2, JLayeredPane.MODAL_LAYER);
        this.add(layeredPane);


    }

    private void addListeners(){
        this.listener = new ScreenStackListener(this, frame);
        this.addMouseListener(listener);
        this.addMouseMotionListener(listener);
        this.addKeyListener(listener);
        Timer timer = new Timer(AspectFrame.DELAY_MS, listener);
        timer.start();
    }

    public void goToScreen(int index){
        CardLayout cl = (CardLayout)(screenStack.getLayout());
        cl.show(screenStack, "" + index);
    }

    private void addGame(){
        ScreenCardTDC gameScreen = new GameScreen();
        screenStack.add(gameScreen , "0");
        currentScreen = gameScreen;
    }

    @Override
    public void mouseMovement(int x, int y) {
        currentScreen.mouseMovement(x,y);
    }

    @Override
    public void handleClick(int x, int y) {
        currentScreen.handleClick(x, y);
    }

    @Override
    public void doGameTick() {
        box.tick();
        box2.tick();
        currentScreen.doGameTick();
        this.repaint();
    }

    @Override
    public void triggerHeldInput(int key) {
        currentScreen.triggerHeldInput(key);
    }

    public void keyPressed(int keyCode, int modifiers) {
        System.out.println(keyCode);
    }

    public void keyTyped(char keyChar) {
        System.out.println(keyChar);
    }

    private void setupKeyBinds() {
        this.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke('z'), "z");
        this.getActionMap().put("z", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                listener.setCursorBehavior(ScreenStackListener.CURSOR_UNRESTRICTED);
                System.out.println("Cursor UnRestricted");
            }
        });
        this.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke('x'), "x");
        this.getActionMap().put("x", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                listener.setCursorBehavior(ScreenStackListener.CURSOR_RESTRICTED);
                System.out.println("Cursor Restricted");
            }
        });
        this.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke('c'), "c");
        this.getActionMap().put("c", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                listener.setCursorBehavior(ScreenStackListener.CURSOR_BOUND);
                System.out.println("Cursor Bound");
            }
        });
    }


    //REKEYBIND VIA KEY PRESSED
    ////this.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke(keyCode, modifiers), "rotateTower");
}
