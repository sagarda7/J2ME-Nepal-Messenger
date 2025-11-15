
import java.util.*;
 
import javax.microedition.lcdui.*;

 
 
public class Menu {
    
    private String leftOption; // will be displayed when menu is inactive
    private String rightOption; // will be displayed when menu is inactive
    private String cancelOption = "Cancel"; // also may be "Back" or something else
    private String[] menuOptions;
    private String middleOption="";
    
    private int padding = 1; // just like in CSS
    private int barPad=8;
    int height=0,width=0;
    int fontHeight;
    Font font;
    private Gradient gradient;
    
    /**
     * Creates a new instance of Menu.
     */
    public Menu(String leftOption, String rightOption, String[] menuOptions) {
        
        this.leftOption = leftOption;
        this.rightOption = rightOption;
        this.menuOptions = menuOptions;
        font = Font.getFont(Font.FACE_PROPORTIONAL, Font.STYLE_PLAIN, Font.SIZE_SMALL);
        
        fontHeight = font.getHeight();
        gradient=new Gradient();
        
    } // end constructor
    
    
    public void setLeftOptionText(String value)
    {
        this.leftOption=value;
    }
    
    public void setRightOptionText(String value)
    {
        this.rightOption=value;
    }
    
    public void setMiddleOptionText(String value)
    {
        this.middleOption=value;
    }
    
    
    
    public void drawInactiveMenu(Canvas canvas, Graphics g) {
        
        // create inactive menu font
        
        
        
        // clear inactive menu background
        
        width = canvas.getWidth();
        height = canvas.getHeight();
        
        //g.setColor(0x0EB4C8);
        //g.drawLine(0, (height - fontHeight - 2 *barPad)-1, 0, (height - fontHeight - 2 * barPad)-1);
        //g.setColor(0x84DAF3); // grey color
        //g.fillRect(0, height - fontHeight - 2 * barPad, width, height);
        gradient.gradientBox(g,0x84DAF3,0x336699,0, height - fontHeight - 2 * barPad,width,40,gradient.VERTICAL);
        // draw left and right menu options
        //System.out.println("Screen Height "+height+" Top menubar "+( fontHeight - 2 * padding));
        
        g.setFont(font);
        g.setColor(0x000000); // black
        
        g.drawString(leftOption, barPad, height - barPad, g.LEFT | g.BOTTOM);
        g.drawString(middleOption, width/2, height - barPad, g.HCENTER | g.BOTTOM);
        g.drawString(rightOption, width - barPad, height - barPad, g.RIGHT | g.BOTTOM);
        //canvas.flushGraphics();
        
    } // end drawInactiveMenu
    
    public int getMenuBarHeight()
    {
        return  fontHeight + 2 * barPad;
    }
    
    
    public void drawActiveMenu(Canvas canvas, Graphics g, int selectedOptionIndex) {
        
        // create active menu font
        
       //  Font font = Font.getFont(Font.FACE_PROPORTIONAL, Font.STYLE_PLAIN, Font.SIZE_SMALL);
        
        //int fontHeight = font.getHeight();
        
        // clear menu bar background
        
        int width = canvas.getWidth();
        int height = canvas.getHeight();
        
        //g.setColor(0x84DAF3);
        //g.fillRect(0, height - fontHeight - 2 * padding, width, height);
        //g.fillRect(0, height - fontHeight - 2 * barPad, width, height);
        // draw default menu bar options
        gradient.gradientBox(g,0x84DAF3,0x336699,0, height - fontHeight - 2 * barPad,width,40,gradient.VERTICAL);
        g.setFont(font);
        g.setColor(0x000000); // black
        
        // draw "Cancel" option
        g.drawString(cancelOption, width - barPad, height - barPad, g.RIGHT | g.BOTTOM);
        //canvas.flushGraphics();
        
        // draw menu options
        
        if (menuOptions != null) {
            
            // check out the max width of a menu (for the specified menu font)
            
            int menuMaxWidth = 0;
            int menuMaxHeight = 0;
            int currentWidth = 0;
 
            // we'll simply check each option and find the maximal width
 
            for (int i = 0; i < menuOptions.length; i++) {
                
                currentWidth = font.stringWidth(menuOptions[i]);
                
                if (currentWidth > menuMaxWidth) {
                    menuMaxWidth = currentWidth; // update
                }
                
                menuMaxHeight += fontHeight + padding; // for a current menu option
                
            } // end for each menu option
            
            menuMaxWidth += 2 * padding; // padding from left and right
            
            // now we know the bounds of active menu
            // draw active menu's background
            
            g.setColor(0xD2F8FD);
            g.fillRect(0, // x
                       height - fontHeight - 2 * barPad - menuMaxHeight, // y
                       menuMaxWidth,
                       menuMaxHeight);
            
            g.setColor(0x84DAF3);
            
           
            g.drawRect(0, // x
                       height - fontHeight - 2 * barPad - menuMaxHeight, // y
                       menuMaxWidth,
                       menuMaxHeight);
            
            // draw menu options (from up to bottom)
            
            g.setFont(font);
            
            int menuOptionX = padding;
            int menuOptionY = height - fontHeight - 2 * barPad - menuMaxHeight + padding;
            
            for (int i = 0; i < menuOptions.length; i++) {
                
                if (i != selectedOptionIndex) { // draw unselected menu option
                    
                    g.setColor(0x000000); // black
                    
                } // end if draw unselected menu option
                else { // draw selected menu option
                    
                    /**
                     * The simplest way to separate selected menu option
                     * is by drawing it with different color.
                     * However, it also may be painted as underlined text
                     * or with different background color.
                     */
                    int singleMenuHeight=menuMaxHeight/menuOptions.length;
                    int selectedMenuY=(height - fontHeight - 2 * barPad - menuMaxHeight)+(i)*(singleMenuHeight);
                    g.setColor(0x19535A); //dark blue
                    g.fillRect(0,selectedMenuY,menuMaxWidth,singleMenuHeight);
                    g.setColor(0xFFFFFF); // blue
                } // end if draw selected menu option
                
                g.drawString(menuOptions[i], menuOptionX, menuOptionY, g.LEFT | g.TOP);
                
                menuOptionY += padding + fontHeight;
                
            } // end for each menu option
            
            //canvas.flushGraphics();
            
        } // end if menu options were specified
        
    } // end drawActiveMenu
    
} // end Menu.java