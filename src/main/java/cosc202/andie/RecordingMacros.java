/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cosc202.andie;

import java.awt.event.ActionEvent;
import javax.swing.Action;
import javax.swing.ImageIcon;

/**
 *
 * @author winnie
 */
public class RecordingMacros extends ImageAction {

    private ImageAction wrappedAction;
    private MacroAction macroVersion;

    public RecordingMacros(ImageAction action, MacroAction macroVersion) {
        super((String) action.getValue(Action.NAME),
              (ImageIcon) action.getValue(Action.SMALL_ICON),
              (String) action.getValue(Action.SHORT_DESCRIPTION),
              (Integer) action.getValue(Action.MNEMONIC_KEY));
        this.wrappedAction = action;
        this.macroVersion = macroVersion;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // recprd the macro version if recording
        if (Andie.isRecording && Andie.currentMacro != null) {
            Andie.currentMacro.addAction(macroVersion);
        }

        //the effect
        wrappedAction.actionPerformed(e);
    }
}


