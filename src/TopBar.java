/*
 * TopBar.java
 *
 * Created on August 5, 2009, 2:43 PM
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

/**
 *
 * @author Sagar Devkota
 */
import java.util.*;
 
import javax.microedition.lcdui.*;
public class TopBar {
    public int HEIGHT=25;
    public int BGCOLOR=0x84DAF3;
    public int FORECOLOR=0x000000;
    private Font font;
    private String caption;
    private Gradient gradient;
    private String rightText="Users";
    /** Creates a new instance of TopBar */
    public TopBar(String caption) {
        gradient=new Gradient();
        this.caption=caption;
        font=Font.getFont(Font.FACE_PROPORTIONAL,Font.STYLE_BOLD,Font.SIZE_SMALL);
               
    }
    public void setRigthTopText(String text)
    {
        this.rightText=text;
    }
    public void paintBar(Graphics g,Canvas canvas)
    {
        
        gradient.gradientBox(g,BGCOLOR,0x336699,0,0,canvas.getWidth(),HEIGHT,gradient.VERTICAL);
        g.setColor(FORECOLOR);
        g.setFont(font);
        g.drawString(caption,3,3,Graphics.TOP|Graphics.LEFT);
         g.drawString(rightText,canvas.getWidth(),3,Graphics.TOP|Graphics.RIGHT);
        
    }
    
}
