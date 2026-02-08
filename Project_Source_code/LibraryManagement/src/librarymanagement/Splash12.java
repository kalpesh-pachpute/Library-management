/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package librarymanagement;

import java.awt.Dimension;
import java.awt.Toolkit;
import javax.swing.JFrame;
import javax.swing.JWindow;

/**
 *
 * @author Prakash
 */
public class Splash12 {
   public static void main(String args[])
   {
       Dimension screen=Toolkit.getDefaultToolkit().getScreenSize();
       int x=(screen.width-920)/2;
       int y=(screen.height-650)/2;
       JWindow win=new JWindow();
       Splash1 s=new Splash1();
       win.setContentPane(s);
       win.setBounds(x, y, 920, 650);
       win.setVisible(true);
    
    
       try
       {
           for(int i=1;i<=100;i++)
           {
               Thread.sleep(100);
               s.abc(i);
       
           }
  
       }
       catch(Exception e)
       {
           
       }
       LoginUser h=new LoginUser();
       h.setBounds(500, 300, 500, 300);
               h.setVisible(true);
                       win.setVisible(false);
       
   }
    
}
