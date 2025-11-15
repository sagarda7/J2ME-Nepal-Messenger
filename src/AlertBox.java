/*
 * AlertBox.java
 *
 * Created on August 8, 2009, 10:29 AM
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

/**
 *
 * @author Sagar Devkota
 */
import javax.microedition.lcdui.*;
import java.io.*;
import java.util.*;
public class AlertBox  {
    private int height;
    private int width;
    Font font = Font.getFont(Font.FACE_PROPORTIONAL,Font.STYLE_PLAIN,Font.SIZE_SMALL);
    private String text="";
    private String command="OK";
    private Gradient gradient=new Gradient();
    private int margin=10;
    private int padding=3;
    int left,top;
    String[] rows;
    int interline=1;
    /** Creates a new instance of AlertBox */
    public AlertBox(String text) {
        
       
        this.text=text;
        
    }
    
    public void show(Graphics g)
    {
       
        this.width=PublicVars.mainMidlet.dimension.getScreenWidth()-2*margin;
        left=(PublicVars.mainMidlet.dimension.getScreenWidth()-width)/2;
        rows=PublicVars.getTextRows(this.text,font,width-2*padding);
        height=font.getHeight()*rows.length+(2*padding);
        top=(PublicVars.mainMidlet.dimension.getScreenHeight()-height)/2;
          //border
            
         g.setColor(0xF0FC9D);// border
         g.drawRect(left,top,width,height);
         gradient.gradientBox(g,0xF4FCBE,0xFFFFF,left+1,top+1,width-1,height-1,gradient.VERTICAL);  //pachhi 2 banayera herne
         g.setColor(0x00000);
        for(int i=0; i<rows.length; i++)
        {
             g.drawString(rows[i].substring(0,rows[i].length()), left+padding, i * (font.getHeight() + interline)+top, Graphics.TOP | Graphics.LEFT); 
        }
        
        
    }
    
    
    
    
   

    
}
