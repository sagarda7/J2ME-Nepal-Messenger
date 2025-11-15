
import java.util.*;
 
import javax.microedition.lcdui.*;

 

 
import java.io.*;
import javax.microedition.io.*;
//import javax.microedition.io.file.*;
 
 
class GUI extends Canvas {
    
    
    private Display display;
    private Graphics g;
    private Font font;
    
    private int width = 0;
    private int height = 0;
    
    public Menu menu;
    
    private String leftOption;
    private String rightOption;
    private String middleOption="";
    private String[] menuOptions;
    
    private int currentlySelectedIndex = 0;
    
    public boolean menuIsActive = false;
    
    
    /**
     * Creates a new instance of GUI.
     */
    public GUI(String leftOption,String rightOption){
        
        //super(false);
        setFullScreenMode(true);
        
       // this.midlet = midlet;
        
        font = Font.getFont(Font.FACE_SYSTEM, Font.STYLE_PLAIN, Font.SIZE_SMALL);
        
      
        
        width = getWidth();
        height = getHeight();
        
        
        
       this.leftOption=leftOption;
       this.rightOption=rightOption;
        menuOptions = new String[] {"About", "Show Users","Settings","Help", "Exit"};
        
        menu = new Menu(this.leftOption, this.rightOption, menuOptions);
        
    } // end constructor
    
   
    
    
   
    
    // softkey codes may vary from phone to phone
    // -6 and -7 values are OK on Nokia phones
 
    private int LEFT_SOFTKEY_CODE = -6; // check it for your phone model
    private int RIGHT_SOFTKEY_CODE = -7; // check it for your phone model
    
    
    protected void keyPressed(int keyCode) {
        
        // work with menu according to its current state
        int key=getGameAction(keyCode);
        if(keyCode==LEFT_SOFTKEY_CODE)
        {
            menuIsActive=true;
        }
        
        if(keyCode==RIGHT_SOFTKEY_CODE)
        {
            
            menuIsActive=false;
            
        }
       if(menuIsActive)
       {
            if (key == UP) {
 
                currentlySelectedIndex--;
 
                if (currentlySelectedIndex < 0) {
 
                    currentlySelectedIndex = 0; // stay within limits
 
                }
                
                
                
               // menu.drawActiveMenu(this, g, currentlySelectedIndex); // repaint active menu
 
            } // end if UP button was pressed
            else if (key == DOWN) {
 
                currentlySelectedIndex++;
 
                if (currentlySelectedIndex >= menuOptions.length) {
 
                    currentlySelectedIndex = menuOptions.length - 1; // stay within limits
                
                }
                
                
                
                //menu.drawActiveMenu(this, g, currentlySelectedIndex); // repaint active menu
 
            } // end if DOWN button was pressed
            else if (key == FIRE) {
                
                if(menuOptions[currentlySelectedIndex].equals("Exit"))
                {
                    PublicVars.mainMidlet.destroyApp(false);
                    PublicVars.mainMidlet.notifyDestroyed();
                    
                }
                 if(menuOptions[currentlySelectedIndex].equals("About"))
                {
                    PublicVars.ircClient.threadStop=true;
                    Display.getDisplay(PublicVars.mainMidlet).setCurrent(new About(PublicVars.mainScreen));
                    
                }
                if(menuOptions[currentlySelectedIndex].equals("Show Users"))
                {
                    PublicVars.mainScreen.menu.selectedTab=1;
                    
                }
                
                
                
                menuIsActive = false;
                
            } // end if FIRE button was pressed
       }
        
        
        
        
    } // end keyPressed
    
    
    public void setLeftOptionText(String value)
    {
        this.leftOption=value;
        menu.setLeftOptionText(value);
    }
    
    public void setRightOptionText(String value)
    {
        this.rightOption=value;
        menu.setRightOptionText(value);
    }
    
     public void setMiddleOptionText(String value)
    {
        this.middleOption=value;
        menu.setMiddleOptionText(value);
    }
   
    
    public void paint(Graphics g)
    {
        if(menuIsActive)
        {
            menu.drawActiveMenu(this,g,currentlySelectedIndex);
        }
        else
        {
            menu.drawInactiveMenu(this,g);        
        }
    }

    
    
} // end GUI.java