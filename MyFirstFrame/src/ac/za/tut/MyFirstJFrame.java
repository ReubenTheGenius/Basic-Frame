/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ac.za.tut;

import java.awt.Color;
import javax.swing.JFrame;

public class MyFirstJFrame extends JFrame 
{
    public MyFirstJFrame(){
        setTitle("My First Gui");
        setSize(200,250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setForeground(Color.BLUE);
        setVisible(true);
    }
    
}
