/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package housing.catalog;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.util.Scanner;
import javax.swing.BorderFactory;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;

/**
 *
 * @author pawlu
 */
public class HousingCatalog {
   public static JPanel createTextPanel(String title, String body) {
    JPanel panel = new JPanel(new BorderLayout());
    panel.setBorder(BorderFactory.createTitledBorder(title));
    panel.setBackground(new Color(245, 239, 230)); // cozy parchment

    JTextArea text = new JTextArea(body);
    text.setLineWrap(true);
    text.setWrapStyleWord(true);
    text.setEditable(false);
    text.setBorder(new EmptyBorder(10, 10, 10, 10));
    text.setColumns(40);

    panel.add(text, BorderLayout.CENTER);
    panel.setAlignmentX(Component.LEFT_ALIGNMENT);
    return panel;
}
    

    public static void main(String[] args) throws InterruptedException{
        JPanel panel = new JPanel();
        Scanner input = new Scanner (System.in);
        //To begin, normally i watch pages greet and explain to you their purpose, so we can totally try that as well!
        //let's begin saving space for graphic accomodation, first the title will be encapsuled in a box, so let's do that
        //.
        System.out.println("A little Housing Narrative in Russian living styles for the common folks");
        /*our title describes our intention, describing the purpose of old housing structure and the use it had or meaning.
        so it explains the history briefly and why things looked as they did*/
        System.out.println(); //i'll leave a lil space between title and subtitle~
        System.out.println("--A storytelling to the vision and purpose in the housing back then in retro Russian territory, a few examples.--");
        //.
        int hOption;

            houseCatalog.houseCatalog();
            hOption = input.nextInt();
            houseCatalog.catalogNav(hOption);
    }    
    
    public static void restartCatalog() throws InterruptedException{
    main(new String[]{});
    }
}