/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package housing.catalog;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.util.Scanner;
import javax.swing.BorderFactory;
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
public class theApartmentComplex {
    public static JPanel theApartment() throws InterruptedException{
        Scanner input = new Scanner(System.in);
        System.out.println("~The soviet urban peak era~");
        System.out.println("The soviet apartments, started their appearance along with the brutalist architecture in the vast years  ");
        JFrame frame = new JFrame("~The Soviet Complex. Khrushchevka");
        frame.setSize(600, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BoxLayout(frame.getContentPane(), BoxLayout.Y_AXIS));
        
        JPanel pan = new JPanel(new BorderLayout());
        pan.setBorder(BorderFactory.createTitledBorder("The Dacha"));
        pan.setBackground(new Color(245, 220, 150));  
        
        String body = "The construction of these 'brutalist' (from their sharp edges, square construct and off tones and tough brick), did a great job at least in the budget side along the communal housing function.\n"
                       +"serving as an affordable, popular main choice for the population, even modern days. The planning for the apartments used to pay special attention to their kitchen,/n"      
                       +"being usally the biggest room in the house. The kitchen and smaller living room were used both as that and bedrooms, functioning for families up to 4. A main goal was to offer home for everyone /n"      
                       +"meaning possibly various tenants would share a 5-6 roomed apartment.";      
                              
  
        JTextArea text = new JTextArea(body);
        text.setLineWrap(true);
        text.setWrapStyleWord(true);
        text.setEditable(false);
        text.setFont(new Font("Serif", Font.PLAIN, 16));
        text.setBorder(new EmptyBorder(10, 10, 10, 10));
        
        pan.add(text, BorderLayout.CENTER);
        
        ImageIcon dachaImage = new ImageIcon("src/housing/SovietApartment_inside.jpg");
        Image scaled = dachaImage.getImage().getScaledInstance(400, 250, Image.SCALE_SMOOTH);
        JLabel icon = new JLabel(new ImageIcon(scaled));
        pan.add(icon, BorderLayout.SOUTH);
        
        frame.add(pan);
        frame.setVisible(true);
        
        RestartMenu.endMenu();
        return HousingCatalog.createTextPanel("The Gray tones of khrushchevka", body);    
    }
    
}        

