/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package housing.catalog;

import javax.swing.JPanel;
import javax.swing.JTextArea;

/**
 *
 * @author pawlu
 */
public class Panelling {
    public static JPanel panel(){
     JPanel panel = new JPanel();
     JTextArea text = new JTextArea("A little Housing Narrative in Russian living styles for the common folks");
    text.setLineWrap(true);
    text.setWrapStyleWord(true);
    text.setEditable(false);
    panel.add(text);
    
    return panel;
    }
}
