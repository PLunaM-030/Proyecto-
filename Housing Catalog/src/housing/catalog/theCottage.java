/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package housing.catalog;

import javax.swing.JFrame;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

/**
 *
 * @author pawlu
 */
public class theCottage {
    public static JPanel getIzbaPanel() throws InterruptedException{
        int choice;
        
        JFrame frame = new JFrame("~The rural Izba");
        frame.setSize(600, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BoxLayout(frame.getContentPane(), BoxLayout.Y_AXIS));
        
        JPanel pan = new JPanel(new BorderLayout());
        pan.setBorder(BorderFactory.createTitledBorder("The Izba houses"));
        pan.setBackground(new Color(160, 180, 150));
        
        //info in display:
        String body= "The rustic, small and familiar Izba, originally meant to hold peasants, in rather small accomodated houses by the rural areas.\n"
                     + "A typical izba only has one big room, approximately 265 square feet, where peasants cook, eat and sleep, and the central object inside is the stove.\n"
                     + "The very name of izba comes from the stove: in early Russian, izba meant 'the one being heated'. Stoves made of brick or clay were placed on a separate base,\n"
                     + "so that the house wouldn't lean to its side. Inside the stove base, dishes and cookware were stored.\n"
                     + "Curious facts normally were the way the main door was normally put behind the house, representing the personal\n"
                     + "interception from the outdoors to the indoor space, important as a transition from life outside and the cozy personal space inside.\n";
        JTextArea text = new JTextArea(body);
        text.setLineWrap(true);
        text.setWrapStyleWord(true);
        text.setEditable(false);
        text.setFont(new Font("Serif", Font.PLAIN, 16));
        text.setBorder(new EmptyBorder(10, 10, 10, 10));
        
        pan.add(text, BorderLayout.CENTER);
        
        ImageIcon dachaImage = new ImageIcon("src/housing/RussianIzba_interior.jpg");
        Image scaled = dachaImage.getImage().getScaledInstance(400, 250, Image.SCALE_SMOOTH);
        JLabel icon = new JLabel(new ImageIcon(scaled));
        pan.add(icon, BorderLayout.SOUTH);
        
        
        frame.add(pan);
        frame.setVisible(true);
        
        RestartMenu.endMenu();
        return HousingCatalog.createTextPanel("The rustic, cozy Izba", body);
        
    }
    
}
