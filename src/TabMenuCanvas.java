/***
 * 
 * Copyright (C) 2008 Alessandro La Rosa
 *
 * This library is free software; you can redistribute it and/or
 * modify it under the terms of the GNU Lesser General Public
 * License as published by the Free Software Foundation; either
 * version 2 of the License, or (at your option) any later version.
 *
 * This library is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the GNU
 * Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public
 * License along with this library; if not, write to the Free Software
 * Foundation, Inc., 59 Temple Place, Suite 330, Boston, MA  02111-1307  USA
 *
 * Contact: alessandro.larosa@gmail.com
 *
 * Author: Alessandro La Rosa
 */


import java.io.IOException;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Graphics;
import java.util.Enumeration;
import java.util.*;
import javax.microedition.lcdui.*;

public class TabMenuCanvas extends Canvas implements CommandListener
{
	Tab menu = null;
        ScrollableTextFieldExt scrollBox=null;
        UserList userBox=null;
		boolean isUpDown=false;
         GUI menuBar;
         TopBar header;
         private int LEFT_SOFTKEY_CODE = -6; // check it for your phone model
         private int RIGHT_SOFTKEY_CODE = -7; // check it for your phone model
        private Command cmdOk=new Command("OK",Command.OK,1);
        private TextBox txtMessage=new TextBox("Type Message","",5000,TextField.ANY);
        
        
	
	public TabMenuCanvas()
	{
		menu = new Tab(getWidth());
                
                menu.add("Con");
                menu.add("Users");
                menu.pack();
                //menu.updateText("This is Next line to sag","Sag");
                //menu.updateText("Welcome user, Chat System by Sagar Devkota",0);
                //menu.updateText("For more mail me at sagarda7@yahoo.com",0);
                //menu.updateText("Welcome user, Chat System by Sagar",0);
                
                setFullScreenMode(true);
                menuBar=new GUI("Menu"," ");
                header=new TopBar("  mGuff Messanger");
                /*System.out.println("Screen Height "+NepalMessanger.dimension.getScreenHeight());
                System.out.println("Screen Width "+NepalMessanger.dimension.getScreenWidth());
                System.out.println("Header Height"+header.HEIGHT);
                System.out.println("Buttom Menu Height "+menuBar.menu.getMenuBarHeight());
                System.out.println("Tab Height "+menu.getTabHeight());*/
                
                scrollBox=new ScrollableTextFieldExt(NepalMessanger.dimension.getScreenWidth()-5,(NepalMessanger.dimension.getScreenHeight()-header.HEIGHT-menuBar.menu.getMenuBarHeight()-menu.getTabHeight()-10));
                userBox=new UserList(NepalMessanger.dimension.getScreenWidth()-5,(NepalMessanger.dimension.getScreenHeight()-header.HEIGHT-menuBar.menu.getMenuBarHeight()-menu.getTabHeight()-10));
				//keyPressed(-3);// auto press left key to load data in first tab
                txtMessage.addCommand(cmdOk);
                txtMessage.setCommandListener(this);
                
	}
	
	protected void keyPressed(int key)
	{
		//System.out.println(key);
           PublicVars.ircClient.threadStop=true;
            int gameAction = getGameAction(key);
            if(menuBar.menuIsActive)
            {
                menuBar.keyPressed(key);
                isUpDown=true;
                repaint();
            }
            else if(PublicVars.showalert)
            {
               if(gameAction==FIRE)
               {
                   PublicVars.showalert=false;
                   menuBar.setLeftOptionText("Menu");
                   if(menu.getSelectedTab()==0)
                   {
                       menuBar.setMiddleOptionText("Write");
                       
                       
                   }
                   else if(menu.getSelectedTab()>1)
                   {
                       menuBar.setMiddleOptionText("Chat");
                   }
                   repaint();
               }
            }
            else
            {
                   
                    
                    if(gameAction == Canvas.RIGHT)
                    {
                            menu.goRight();
                            if(PublicVars.ircClient.isConnected)
                            {
                                if(menu.getSelectedTab()==0 )
                                {
                                    menuBar.setMiddleOptionText("Write");
                                }
                                else if(menu.getSelectedTab()>1 )
                                {
                                    menuBar.setMiddleOptionText("Chat");
                                }
                                else
                                {
                                    menuBar.setMiddleOptionText("Select");
                                }
                                repaint();
                            }
                    }
                    else if(gameAction == Canvas.LEFT)
                    {
                            menu.goLeft();
                            if(PublicVars.ircClient.isConnected)
                            {
                                if(menu.getSelectedTab()==0 )
                                {
                                    menuBar.setMiddleOptionText("Write");
                                }
                                else if(menu.getSelectedTab()>1 )
                                {
                                    menuBar.setMiddleOptionText("Chat");
                                }
                                else
                                {
                                    menuBar.setMiddleOptionText("Select");
                                }
                            }
                            
                            repaint();
                    }
                    else if(gameAction==Canvas.FIRE)
                    {
                        if(menu.getSelectedTabId().equals("Users"))
                        {
                            
                                if(menu.tabExists(userBox.getSelectedUserName()))
                                {
                                    menu.focus(userBox.getSelectedUserName());
                                    //isUpDown=true;
                                    
                                }
                                else
                                {
                                    menu.add(userBox.getSelectedUserName());
                                    menu.updateText("Wel come to private chatting",userBox.getSelectedUserName());
                                    menu.pack();
                                    //isUpDown=true;
                                }
                            
                            
                            
                            
                            
                        }
                        else if(menu.getSelectedTab()>1 || menu.getSelectedTab()==0)
                        {
                          
                                Display.getDisplay(PublicVars.mainMidlet).setCurrent(txtMessage);
                          
                        }
                        
                        
                        
                        //System.out.println(" Last tab index "+lastIndex);
                        //isUpDown=true;
                        repaint();

                    }

                     else if(gameAction==Canvas.DOWN)
                    {
                        if(menu.getSelectedTabId().equals("Users"))
                        {
                            userBox.scrollDown();
                            userBox.focusDown();
                        }
                        else
                        {
                            scrollBox.scrollDown();
                            
                        }
                        isUpDown=true;
                        repaint();
                    }
                    else if(gameAction==Canvas.UP)
                    {
                         if(menu.getSelectedTabId().equals("Users"))
                        {
                            userBox.scrollUp();
                            userBox.focusUP();
                        }
                        else
                        {
                            scrollBox.scrollUp();
                            
                        }
                         isUpDown=true;
                        repaint();

                    }
                    
                    if(key == LEFT_SOFTKEY_CODE)
                    {
                            menuBar.menuIsActive=true;
                            repaint();
                    }
                    
                    if(key == RIGHT_SOFTKEY_CODE)
                    {
                            //close screipt
                        if(menu.getSelectedTab()>1)// 0 for console and 1 for user
                        {
                            menu.remove(menu.getSelectedTab());
                            menu.pack();
                            repaint();
                        }
                       
                        
                    }
                    
                    
                    //this is for setting close bottton 
                     if(menu.getSelectedTab()>1)
                    {
                        menuBar.setRightOptionText("Close");
                        menuBar.setMiddleOptionText("Chat");
                        repaint();
                    }
                    else
                    {
                        if(menu.selectedTab==1)
                        {
                            menuBar.setMiddleOptionText("Select");
                        }
                        
                         if(menu.selectedTab==0)
                        {
                            menuBar.setMiddleOptionText("Write");
                        }
                    
                        
                        menuBar.setRightOptionText("");
                        repaint();
                    }
                    
                    
            
            }
       
        
                
               
		PublicVars.ircClient.threadStop=false;		
				//repaint();
	}
        
	
	protected void paint(Graphics g)
	{
                
                g.setColor(0xFFFFFF);
                g.fillRect(0,0,getWidth(),getHeight());
                header.paintBar(g,this);
		g.translate(5, header.HEIGHT+4);
		
		menu.paint(g);
		
		g.translate(- 5, -(header.HEIGHT-4));
                g.setColor(0x336699);
                g.setClip(0, 0, getWidth(), getHeight());
                //System.out.println(menu.getTabHeight()Height());
                
                g.translate(5, menu.getTabHeight()+header.HEIGHT+2);
                Enumeration lines=menu.getTextLines(menu.getSelectedTabId());
               	String line="";
                    while(lines.hasMoreElements())
                    {


                        line+=lines.nextElement().toString()+"{|";

                    }
                    line=line.substring(0,line.length()); //remove last line break
                    if(menu.getSelectedTabId().equals("Users"))
                    {
                        if(isUpDown==false)
                        {
                            //System.out.println("Line"+line);
                            userBox.setUsers(line);
                        }
                        isUpDown=false;
                        
                        userBox.paint(g);
                    }
                    else
                    {
                       
                        if(isUpDown==false)
                        {
                            //System.out.println("Line"+line);
                             scrollBox.setText(line);
                        }
                        isUpDown=false;

                        scrollBox.paint(g);
                    }
               
							
								
                
                g.translate(-5,-(menu.getTabHeight()+header.HEIGHT+2));
                g.setClip(0, 0, getWidth(), getHeight());
                //int menuY=getHeight()-100;
                //System.out.println("Menu Bar top y="+(menu.getTabHeight()+header.HEIGHT+scrollBox.scrollbarHeight+2));
                //g.translate(0,(menu.getTabHeight()+header.HEIGHT+scrollBox.scrollbarHeight+2));
                //g.translate(0,-10);
                
               // g.translate(0,-(menu.getTabHeight()+header.HEIGHT+scrollBox.scrollbarHeight+2));
                //g.translate(0,-menuY);
                //g.translate(0,-(getHeight()-20));
                 menuBar.paint(g);
                if(PublicVars.showalert)
                {
                    new AlertBox(PublicVars.welcomeMessage).show(g);
                    menuBar.setLeftOptionText("");
                    menuBar.setMiddleOptionText("Dismiss");
                    menuBar.setRightOptionText(" ");
                    menuBar.paint(g);
                    
                }
               
                //Display.getDisplay(PublicVars.mainMidlet).callSerially(PublicVars.ircClient);
                
                
	}
        
        public void paintUpdate()
        {
            repaint();
        }
        
  public void commandAction(Command command, Displayable displayable) 
  {
    
   if (command == cmdOk) 
    {
        
                            try{
                              menu.updateText("Me>>"+txtMessage.getString(),menu.getSelectedTabId());
                              if(menu.getSelectedTab()>1)
                              {
                                PublicVars.ircClient.os.write(("PRIVMSG "+menu.getSelectedTabId()+" :"+txtMessage.getString()+" \r\n").getBytes());  
                                PublicVars.ircClient.os.flush();
                              }
                              else if(menu.getSelectedTab()==0)
                              {
                                PublicVars.ircClient.os.write(("PRIVMSG #"+PublicVars.channel+" :"+txtMessage.getString()+" \r\n").getBytes());  
                                PublicVars.ircClient.os.flush();
                              }
                              txtMessage.setString("");
                              Display.getDisplay(PublicVars.mainMidlet).setCurrent(PublicVars.ircClient.mainScreen);
                              
                            }
                            catch(IOException ie)
                            {
                                
                            }
    }
  }
}


