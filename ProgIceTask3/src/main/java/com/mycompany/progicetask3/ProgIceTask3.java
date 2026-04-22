/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.progicetask3;
import java.util.Scanner;
/**
 *
 * @author moran
 */
public class ProgIceTask3 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Enter a string: ");
        String text = input.nextLine();
        
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            
            System.out.println(ch + " -> " + (int) ch);
        }
        
        input.close();
    }
}
