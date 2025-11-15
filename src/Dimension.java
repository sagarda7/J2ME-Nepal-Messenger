/*
 * Dimension.java
 *
 * Created on April 11, 2009, 9:30 AM
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

/**
 *
 * @author Sagar Devkota
 */
import javax.microedition.lcdui.*;
public class Dimension extends Canvas {
    
    /** Creates a new instance of Dimension */
    private Display d;
    private int h,w;
    public Dimension(Display d) {
        setFullScreenMode(true);
        this.d=d;
        
        h=getHeight();
        w=getWidth();
        
    }
    
    protected void paint(Graphics g)
    {
        
    }
    
    public int getScreenHeight()
    {
        return h;
    }
    
    public int getScreenWidth()
    {
        return w;
    }
    
}
