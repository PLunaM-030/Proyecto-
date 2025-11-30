/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package housing.catalog;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.Image;
import java.util.Scanner;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;

/**
 *
 * @author pawlu
 */
public class theDacha {
    public static JPanel getDachaPanel() throws InterruptedException{
        Scanner input = new Scanner(System.in);
        
        JFrame frame = new JFrame("~The Dacha vibrant getaway");
        frame.setSize(600, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BoxLayout(frame.getContentPane(), BoxLayout.Y_AXIS));
        
        JPanel pan = new JPanel(new BorderLayout());
        pan.setBorder(BorderFactory.createTitledBorder("The Dacha"));
        pan.setBackground(new Color(240, 239, 180));  
        
        String body = "The dacha served a more recreative, vacational purpose for the wealth families, with the colorful and vibrant colors ressembling the warm season they were used in.\n"
                     +"Usually built with a porch, grand ornamented windows that left free view to the exterior and more. The dacha was meant to offer the wealthy an escapade to a natural retreat,\n"
                     +"allowing to switch from a city panoram to the naturalist perspective. They accostumed to stay from spring to early autumn, recreating the activities of growing crops, maintaining\n"
                     +"a garden and more outdoor activities that offered these families, often families of important role individuals, a break from city noise.";        
  
        JTextArea text = new JTextArea(body);
        text.setLineWrap(true);
        text.setWrapStyleWord(true);
        text.setEditable(false);
        text.setFont(new Font("Serif", Font.PLAIN, 16));
        text.setBorder(new EmptyBorder(10, 10, 10, 10));
        
        pan.add(text, BorderLayout.CENTER);
        
        ImageIcon dachaImage = new ImageIcon("src/housing/DreamDacha.jpg");
        Image scaled = dachaImage.getImage().getScaledInstance(400, 250, Image.SCALE_SMOOTH);
        JLabel icon = new JLabel(new ImageIcon(scaled));
        pan.add(icon, BorderLayout.SOUTH);
        
        frame.add(pan);
        frame.setVisible(true);
        
        RestartMenu.endMenu();
        return HousingCatalog.createTextPanel("The Dacha Vibrant Getaway", body);    
    }
    
}
