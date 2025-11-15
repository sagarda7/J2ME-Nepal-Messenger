
/*
 * ScrollableTextFieldExt.java
 *
 * Created on August 3, 2009, 10:14 PM
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

/**
 *
 * @author Sagar Devkota
 */
import javax.microedition.lcdui.*;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import java.util.*;

public class UserList {
   

    int scrollbarWidth = 4;
    int scrollbarHeight = 0;
    int scrollbarTop = 0;
    int scrollbarColor = 0x84DAF3;

    int borderWidth = 1;
    int borderColor = 0x84DAF3;
    int bgColor = 0xffffff;

    Font textFont = Font.getFont(Font.FACE_PROPORTIONAL,Font.STYLE_PLAIN,Font.SIZE_SMALL);
    int textColor = 0x000000;

    int padding = 0;
    int interline = 5;
    static final String VOID_STRING = "";
    static final char SPACE_CHAR = ' ';
    int width = 0;
    int height = 0;
    int innerWidth = 0;
    int innerHeight = 0;

    int currentY = 0;
    int textHeight = 0;
    int selectedIndex=0;

    String[] textRows = null;
    int SCROLL_STEP = (interline + textFont.getHeight());
    int curY=0;
    Image user=null;
    
public UserList(int width, int height)
{
    this.width = width;
    this.height = height;

    this.innerWidth = width - 2 * borderWidth - 2 * padding - scrollbarWidth;
    this.innerHeight = height - 2 * borderWidth - 2 * padding;
    
   
}
    
    /** Creates a new instance of ScrollableTextFieldExt */

public void setText(String text)
{
    //try{
	this.textRows = PublicVars.getTextRows(text, textFont, innerWidth);
	//System.out.println(text);
	this.textHeight = textRows.length * (interline + textFont.getHeight());
	
	scrollbarHeight = Math.min(innerHeight, innerHeight * innerHeight / textHeight);
 
	scrollbarTop=0;
		
	currentY = 0;
        
       // scroll(-TabMenu.dimension.getScreenHeight());
        
    //}
    //catch(ArithmeticException ae)
    //{
        
    //}
       
}

public void setUsers(String text)
{
    try{
	this.textRows = PublicVars.getTextRows(text, textFont, innerWidth);
	//System.out.println(text);
	this.textHeight = textRows.length * (interline + textFont.getHeight());
	
	scrollbarHeight = Math.min(innerHeight, innerHeight * innerHeight / textHeight);
 
	//scrollbarTop=0;
		
	//currentY = 0;
        
        
        //scroll(-TabMenu.dimension.getScreenHeight());
        
    }
    catch(ArithmeticException ae)
    {
        
    }
       
}

public String getSelectedUserName()
{
    String prefix=textRows[selectedIndex].substring(0,1);
    String selUser=null;
    if(prefix.equals("@") || prefix.equals("+") || prefix.equals("%") || prefix.equals("~"))
    {
       selUser= textRows[selectedIndex].substring(1,textRows[selectedIndex].length()-1);
    }
    else
    {
        selUser=textRows[selectedIndex].substring(0,textRows[selectedIndex].length()-1);
    }
    return selUser;
}
public void scrollDown()
{
	scroll(SCROLL_STEP);
}
public void scrollUp()
{
	scroll(- SCROLL_STEP);	
}

public void focusUP()
{
    
    focus(-1);
    
}

public void focusDown()
{
    
    focus(1);
    
}
public void focus(int delta)
{
    selectedIndex+=delta;
    curY=selectedIndex*SCROLL_STEP;
    if(textRows.length>0)
    {
        if(selectedIndex<0)
        {
            selectedIndex=0;
            
        }
        else
        {
            try
            {
                selectedIndex=Math.min(textRows.length-2,selectedIndex);
            }
            catch(ArithmeticException ex)
            {
                
            }
            
        }
    }
}
private void scroll(int delta) 
{
    try{
	currentY += delta;
	
	if(currentY < 0)
	{
		currentY = 0;
	}
	else if(currentY > textHeight - innerHeight)
	{
            try{
		currentY = Math.max(0, textHeight - innerHeight+delta);
            }
            catch(ArithmeticException ae)
            {
                
            }
	}
 
	scrollbarTop = innerHeight * currentY / textHeight;
    }
    catch(ArithmeticException ae)
    {
        
    }
	
    //System.out.println("Inside scroll() innerHeight"+innerHeight+" curY="+currentY+" text height "+textHeight+" Scroll Bar top "+scrollbarTop);
	//repaint();
}






public void paint(Graphics g)
{
        //g.setColor(0x84DAF3);
        //g.fillRect(0, -5, width,5);
	g.setColor(borderColor);
        g.fillRect(0, 0, width, height);
		
	g.setColor(bgColor);
	g.fillRect(borderWidth, borderWidth, width - 2 * borderWidth, height - 2 * borderWidth);
	
	
	g.setFont(textFont);
	
	g.translate(borderWidth + padding, borderWidth + padding);
	
	g.setClip(0, 0, innerWidth, innerHeight);
	
	if(textRows != null)
	{       int x=0;
                
		for(int i = 0; i < textRows.length-1; i++)
		{
                           // System.out.println(textRows[i]);
                            if(i==selectedIndex)
                            {
                                
                                g.setColor(0x84DAF3);
                               
                                //g.fillRect(0,x * (textFont.getHeight() + interline) - currentY,width, (textFont.getHeight() + interline) - currentY);
                                
                                g.fillRect(0,x * (textFont.getHeight() + interline) - currentY,width,SCROLL_STEP);
                                
                                
                                g.setColor(0xFFFFFF);
                            }
                            else
                            {
                                g.setColor(textColor);
                                
                            }
                            g.drawString(textRows[i].substring(0,textRows[i].length()-1), 20, x * (textFont.getHeight() + interline) - currentY, Graphics.TOP | Graphics.LEFT); 
                            //System.out.println(textRows[i]);
                                try
                                {
                                  if(user==null)
                                  {
                                     user=Image.createImage("/user.png");
                                  }
                                  g.drawImage(user,0,x * (textFont.getHeight() + interline) - currentY+1,Graphics.LEFT|Graphics.TOP);

                                }
                                catch(Exception e)
                                {


                                }
                            
                            if(textRows[i].substring(textRows[i].length()-1,textRows[i].length()).equals("{"))
                            {
                               
                                g.setColor(0xF8F8F8);
                                g.setStrokeStyle(Graphics.SOLID);
                                g.drawLine(0,++x * (textFont.getHeight() + interline) - currentY,width,x * (textFont.getHeight() + interline) - currentY);
                                g.setColor(0,0,0);
                                
                            }
                            else
                            {
                            x++;
                            }
                      
		}
                try{
                    this.textHeight = (x-1) * (interline + textFont.getHeight());
                    
                    this.scrollbarHeight = Math.min(innerHeight, innerHeight * innerHeight / textHeight);
                    
                }
                catch(ArithmeticException ae)
                {
                    
                }
        }
        
	
	g.setClip(0, 0, width, height);
	
	g.setColor(scrollbarColor);
        g.fillRect(innerWidth, 0, scrollbarWidth, innerHeight);
        g.setColor(0xFFFFFF);
	//System.out.println(scrollbarTop);
	g.fillRect(innerWidth+1, scrollbarTop, scrollbarWidth-2, scrollbarHeight);
	
	
	g.translate(- (borderWidth + padding), - (borderWidth + padding));
}


public static String[] splitString(String str, String delims) {
		if (str == null)
			return null;
		else if (str.equals("") || delims == null || delims.length() == 0)
		        return new String[] {str};

		String[] s;
	  	Vector v = new Vector();
		int pos, newpos;

		pos = 0;
		newpos = str.indexOf(delims, pos);

		while(newpos !=-1) {
			v.addElement(str.substring(pos, newpos));
			pos = newpos + delims.length();
			newpos = str.indexOf(delims, pos);
		}
		v.addElement(str.substring(pos));
		
		s = new String[v.size()];
		for(int i=0; i<s.length; i++) {
			s[i] = (String) v.elementAt(i);
		}
		return s;
	}
   
}
