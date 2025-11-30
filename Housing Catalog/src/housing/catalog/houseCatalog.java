/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package housing.catalog;

import javax.swing.BoxLayout;
import javax.swing.JFrame;

/**
 *
 * @author pawlu
 */
public class houseCatalog {
    public static void houseCatalog(){
        //This will print the catalog menu for us...
        System.out.println("1~ The charming Dacha getaway vacation cottage");
        //Displays Example Image
        System.out.println("2~ The cozy Izba, countryside cabin");
        //DEI
        System.out.println("3~ The nostalgic urban apartment ");
        //DEI
        }
    public static void catalogNav(int hOption) throws InterruptedException{
    JFrame frame = new JFrame("Housing Catalog");
    frame.setLayout(new BoxLayout(frame.getContentPane(), BoxLayout.Y_AXIS));
    switch(hOption){
        case 1 -> {
            frame.add(theDacha.getDachaPanel());
            }
        case 2 -> {
            theCottage.getIzbaPanel();
            }
        case 3 -> {
            theApartmentComplex.theApartment();
            }
        case 0 -> System.out.println("Thanks for the visit~, we hope it was useful!");
        default -> System.out.println("Unable to find option... Maybe a tiny mistake, write 1-3 to select an option~");
        }
    }
}