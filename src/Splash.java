import java.util.*;
import javax.microedition.lcdui.*;

import java.io.*;
public class Splash extends Canvas 
{
    private Display     display;
    private Displayable next;
    private Timer       timer = new Timer();
	private Image img;
        private Font font=Font.getFont(Font.FACE_PROPORTIONAL,Font.STYLE_PLAIN,Font.SIZE_SMALL);

    public Splash(Display display, Displayable next)
    {
		
        this.display = display;
        this.next = next;
        display.setCurrent( this );
		
		setFullScreenMode(true);
		
		
	   
	   try{
               if(getHeight()>300)
               {
                    img=Image.createImage("/splashbig.png");
               }
               else
               {
                   img=Image.createImage("/splash.png");
               }
		
		
		
		}
		catch(IOException e)
		{
		
		}
    }

   public void keyPressed( int keyCode ){
        dismiss();
    }

    public void paint( Graphics g ){
        // do your drawing here
		
		int width = getWidth();
		    int height = getHeight();
		    g.setColor(255,255,255);
		    g.fillRect(0, 0, width , height);
		g.setColor(183,251,121);
		
		try{
		g.drawImage(img,width/2,height/2,Graphics.VCENTER | Graphics.HCENTER);
                }
                catch(NullPointerException ex)
                {
                    
                }
                g.setColor(0x336699);
                g.setFont(font);
                String rows[]=PublicVars.getTextRows("© 2009,Genx Software Pokhara",font,getWidth()-5);
                int interline=2;
                int top=getHeight()-(font.getHeight()*rows.length)+rows.length*interline;
                for(int i=0; i<rows.length; i++)
                {
                    g.drawString(rows[i],getWidth()/2,i * (font.getHeight() + interline)+top,Graphics.HCENTER | Graphics.BOTTOM);
                }
    }

    public void pointerPressed( int x, int y ){
        dismiss();
    }

    public void showNotify()
    // called automatically when the Canvas is put on screen
    {  timer.schedule( new CountDown(), 5000 );  
               // CountDown started after 5 secs
    }

    private void dismiss(){
        timer.cancel();
        display.setCurrent( next );
    }

    // ----------------------------------------
    private class CountDown extends TimerTask 
    {
        public void run(){
            dismiss();
        }
    }
}