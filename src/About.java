import java.util.*;
import javax.microedition.lcdui.*;
import java.io.*;
public class About extends Canvas 
{
    
	private Image img;
        private Font font=Font.getFont(Font.FACE_PROPORTIONAL,Font.STYLE_PLAIN,Font.SIZE_SMALL);
        GUI menuBar=new GUI("Menu","Close");;
        private TopBar head=new TopBar("About Developer");
        
         private ScrollableTextFieldExt scrollText;
        TabMenuCanvas handler;
    public About(TabMenuCanvas handler)
    {
                setFullScreenMode(true);
		this.handler=handler;
                
        
		
		
	   
	   try{
               if(NepalMessanger.dimension.getScreenHeight()>300)
               {
		img=Image.createImage("/mbl.png");
               }
               else
               {
                img=Image.createImage("/mblsmall.png");
               }
		
		int scrollHeight=(NepalMessanger.dimension.getScreenHeight()-head.HEIGHT-menuBar.menu.getMenuBarHeight()-img.getHeight()-10);  
                scrollText=new ScrollableTextFieldExt(NepalMessanger.dimension.getScreenWidth()-5,scrollHeight);
                scrollText.setText("Nepal Messanger Beta Version | This Sotware is developed by GenX Software Pokhara | | For More | Contact : Sagar Devkota | Phone : +9779804103744 | Email : sagarda7@yahoo.com");
		
		}
		catch(IOException e)
		{
		
		}
           
    }

   public void keyPressed(int keyCode){
        PublicVars.ircClient.threadStop=true;
            if(keyCode==-7)
            {
                
                Display.getDisplay(PublicVars.mainMidlet).setCurrent(handler);
                PublicVars.ircClient.threadStop=false;
                
            }
            int key=getGameAction(keyCode);
            switch(key)
            {
                case Canvas.UP:
                    scrollText.scrollUp();
                    break;
                case Canvas.DOWN:
                    scrollText.scrollDown();
                    break;
            }
            repaint();
        
    }

    public void paint( Graphics g ){
        // do your drawing here
		
		int width = getWidth();
		    int height = getHeight();
		    g.setColor(255,255,255);
		    g.fillRect(0, 0, width , height);
		g.setColor(183,251,121);
		
		try{
                    g.drawImage(img,width/2,head.HEIGHT+5,Graphics.TOP | Graphics.HCENTER);
                }
                catch(NullPointerException ex)
                {
                    
                }
                g.setColor(0x336699);
                g.setFont(font);
                head.paintBar(g,this);
                g.translate(0,head.HEIGHT+img.getHeight()+5);
                scrollText.paint(g);
                g.translate(0,-(head.HEIGHT+img.getHeight()+5));
                
                g.setClip(0, 0, getWidth(), getHeight());
                //int menuY=getHeight()-100;
                //System.out.println("Menu Bar top y="+(menu.getTabHeight()+header.HEIGHT+scrollBox.scrollbarHeight+2));
                //g.translate(0,(menu.getTabHeight()+header.HEIGHT+scrollBox.scrollbarHeight+2));
                //g.translate(0,-10);
                menuBar.paint(g);
                
                //g.drawString("© 2009,Genx Software Pokhara",getWidth()/2,getHeight()-font.getHeight()-10,Graphics.HCENTER | Graphics.BOTTOM);
    }

    

    

   

}