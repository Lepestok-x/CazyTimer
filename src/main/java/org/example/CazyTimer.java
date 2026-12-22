package org.example;
import org.example.components.FieldNumber;
import org.example.components.FunctionButton;
import org.example.components.FunctionTextFieldMask;
import org.example.logic.ArcProgress;
import org.example.logic.Update;
import org.example.math.HitBox;
import org.example.render.Render;
import org.example.logic.TimerLogic;
import org.example.render.Window;

import java.awt.*;
import java.text.ParseException;

public class CazyTimer {
    private static final int width = 400, height = 500;
    private final GridBagConstraints gdc;
    public CazyTimer(Render render, TimerLogic logic, FunctionButton button, FunctionTextFieldMask mask) {
       render.setPreferredSize(new Dimension(width, height));
       this.gdc = new GridBagConstraints();
       render.addElement(button.getStart(), 0, 215, gdc);
       render.addElement(mask.getjFormattedTextField(), 2, -50, gdc);
       render.addElement(button.getSeconds(), -100, 150, gdc);
       render.addElement(button.getMinute(), 0, 150, gdc);
       render.addElement(button.getMinuteFive(), 100, 150, gdc);
       render.addElement(button.getStop(), -100, 175, gdc);
       render.addElement(button.getReset(), 100, 175, gdc);
       render.addElement(mask.getStep(), 120, 115, gdc);
       render.addElement(button.getStep(), 160, 100, gdc);
       render.addElement(button.getDownStep(), 160, 125, gdc);
       button.onFunctionListener();
       render.onMouseListener();
    }
    public static void main(String[] args) throws ParseException {
        FunctionTextFieldMask mask = new FunctionTextFieldMask();
        ArcProgress arcProgress = new ArcProgress(0, 50, 300, 300);
        HitBox hitBox = new HitBox(0, 0, 200, 50);
        HitBox hitBoxMouse = new HitBox(0, 0, 35, 35);
        FieldNumber fieldNumber = new FieldNumber(0, 0, width, height);
        Render render = new Render(arcProgress, fieldNumber, hitBox, hitBoxMouse, mask);
        FunctionButton functionButton = new FunctionButton(mask, fieldNumber);
        Update update = new Update(arcProgress, fieldNumber, functionButton, hitBox, hitBoxMouse, width, height);
        TimerLogic logic = new TimerLogic(update, render, functionButton);
        CazyTimer cazyTimer = new CazyTimer(render, logic, functionButton, mask);
        Window window = new Window(render);
    }
}
