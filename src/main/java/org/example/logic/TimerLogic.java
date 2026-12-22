package org.example.logic;

import org.example.components.FunctionButton;
import org.example.render.Render;

import javax.swing.*;

public class TimerLogic {
    private final Update update;
    private final Render render;
    private final FunctionButton functionButton;
    private Timer timer;
    public TimerLogic(Update update, Render render, FunctionButton functionButton) {
        this.update = update;
        this.render = render;
        this.functionButton = functionButton;
        this.timer = getTimer();
    }

    public Timer getTimer() {
        Timer init = new Timer(16, listener -> {
            update.update();
            render.repaint();
        });
        init.start();
        return init;
    }
}
