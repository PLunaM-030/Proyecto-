/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package housing.catalog;

import java.util.Scanner;

/**
 *
 * @author pawlu
 */
public class RestartMenu {
    
    public static void endMenu() throws InterruptedException{
        Scanner input = new Scanner (System.in);
            int choice;
        System.out.println("Would you like to go back to the menu?");
        System.out.println("type: 1 (go back) | 2 (close)");
        choice = input.nextInt();
            switch(choice){
                case 1 -> {
                    System.out.println("Loading Back to the menu~...");
                    Thread.sleep(1600);
                    HousingCatalog.restartCatalog();}
                default -> {
                    System.out.println("Cancelling...");
                    Thread.sleep(1200);
                    System.out.println("~Thanks for your visit, we hoped it was useful information~");}
                    } 
    }
}