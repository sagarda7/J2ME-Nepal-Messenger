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


import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import java.util.*;

public class Tab extends Canvas
{
	int background = 0xffffff;
	
	int bgColor = 0xcccccc;
	int bgFocusedColor = 0x84DAF3;
	int foreColor = 0x000000;
	int foreFocusedColor = 0xffffff;
        int notifiedColor=0xFB7032;
	int cornerRadius = 6;
	int padding = 0;
	int margin = 2;
	Font font = Font.getFont(Font.FACE_PROPORTIONAL,Font.STYLE_PLAIN,Font.SIZE_SMALL);
	
	int scrollStep = 20;
	
	int selectedTab = 0;	//selected tab index
	int[] tabsWidth = null;	//width of single tabs
	int[] tabsLeft = null;	//left X coordinate of single tabs
	int tabHeight = 0;		//height of tabs (equal for all tabs)
	
	int menuWidth = 0;		//total menu width
	
	int viewportWidth = 0;	//visible viewport width
	int viewportX = 0;		//current viewport X coordinate
        Vector tabs=null;
        Vector[] values=new Vector[100];
        Vector notified=new Vector();
        int fixedWidth;
	
	public Tab(int width)
	{
		tabs=new Vector();
                
                
		
		this.viewportWidth = width;
                for(int i=0; i<values.length; i++)
                {
                    values[i]=new Vector();
                    //notified[i]=new Vector();
                }
		
		fixedWidth=font.stringWidth("      ")+ 2 * padding +  cornerRadius;
	}
	public void pack()
	{
		tabHeight = font.getHeight() + cornerRadius + 2 * padding;
		
		menuWidth = 0;
		
		tabsWidth = new int[tabs.size()];
		tabsLeft  = new int[tabs.size()];
		
		for(int i = 0; i < tabsWidth.length; i++)
		{
                        if(i==selectedTab)
                        {
                            tabsWidth[i] = font.stringWidth(tabs.elementAt(i).toString()) + 2 * padding + 2 * cornerRadius;
                        }
                        else
                        {
                            if(font.stringWidth(tabs.elementAt(i).toString())<fixedWidth)
                            {
                                tabsWidth[i] = font.stringWidth(tabs.elementAt(i).toString()) + 2 * padding + 2 * cornerRadius;
                            }
                            else
                            {
                                tabsWidth[i] = fixedWidth + 2 * padding + 2 * cornerRadius;
                            }
                            
                        }
                        
                        
			tabsLeft[i] = menuWidth;
			
			menuWidth += tabsWidth[i];
			
			if(i > 0)
			{
				menuWidth += margin;
			}
		}
	}
	public void goRight()
	{
		go(+1);
                //System.out.println("Index="+selectedTab+" value: "+values[selectedTab].toString());
	}
	public void goLeft()
	{
		go(-1);
	}
	private void go(int delta)
	{
            PublicVars.ircClient.threadStop=true;
               try{
		int newTab = Math.max(0, Math.min(tabs.size() - 1, selectedTab + delta));
              
		
		boolean scroll = true;
                
                                         
		
		if(newTab != selectedTab && isTabVisible(newTab))
		{
			selectedTab = newTab;
                        pack();       
                        
			
			if(	(delta > 0 && tabsLeft[selectedTab] + tabsWidth[selectedTab] > viewportX + viewportWidth) || 
				(delta < 0 && tabsLeft[selectedTab] < viewportX))
			{
				scroll = true;
			}
			else
			{
				scroll = false;
			}
		}
		if(scroll)
		{
                    
			viewportX = Math.max(0, Math.min(menuWidth - viewportWidth, viewportX + delta * scrollStep));
                    
		}
                    
                    repaint();
                 }
               catch(ArithmeticException ae)
               {
                   
               }
               try{
                    notified.removeElementAt(selectedTab);
               }
               catch(ArrayIndexOutOfBoundsException ae)
               {
                   
               }
                   
            PublicVars.ircClient.threadStop=false;    
	}
        
        public void addNotify(String tabValue)
        {
            
            int delta=getTabIndex(tabValue);
            notified.addElement(Integer.toString(delta));      
            
            
        }
        
        public boolean isNotified(int index)
        {
            int found=notified.indexOf(Integer.toHexString(index));
            if(found==-1)
            {
                return false;
            }
            else
            {
                return true;
            }
            
        }
        
        public void removeNotify(int index)
        {
            int found=notified.indexOf(Integer.toHexString(index));
            if(found==-1)
            {
                //return false;
            }
            else
            {
                
                notified.removeElementAt(found);
            }
            
        }
        public void focus(String tabValue)
	{       int delta=getTabIndex(tabValue);
               try{
		int newTab = Math.max(0, Math.min(tabs.size() - 1,  delta));
               
		
		boolean scroll = true;
                
                                         
		
		if(newTab != selectedTab && isTabVisible(newTab))
		{
			selectedTab = newTab;
                        pack();       
                        
			
			if(	(delta > 0 && tabsLeft[selectedTab] + tabsWidth[selectedTab] > viewportX + viewportWidth) || 
				(delta < 0 && tabsLeft[selectedTab] < viewportX))
			{
				scroll = true;
			}
			else
			{
				scroll = false;
			}
		}
		if(scroll)
		{
                    
			viewportX = Math.max(0, Math.min(menuWidth - viewportWidth, viewportX + delta * scrollStep));
                   
		}
                }
               catch(ArithmeticException ae)
               {
                   
               }
	}
	private boolean isTabVisible(int tabIndex)
	{
		return tabsLeft[tabIndex] < viewportX + viewportWidth &&
			tabsLeft[tabIndex] + tabsWidth[tabIndex] >= viewportX;
	}
        
        public void add(String value)
        {
            tabs.addElement(value);
            
        }
        
        public void remove(String value)
        {
            for(int i=0; i<tabs.size();i++)
            {
                if(tabs.elementAt(i).equals(value))
                {
                    values[i].removeAllElements();
                    tabs.removeElementAt(i);
                    
                }
            }
            repaint();
            
        }
        
        
        public void remove(int index)
        {
                    if(index>1)
                    {
                        //System.out.println("Index="+index+" value: "+values[index].toString());
                        values[index].removeAllElements();
                         //System.out.println("Index="+index+" value: "+values[index+1].toString());
                        tabs.removeElementAt(index);
                        values=PublicVars.linkListUpdate(index,values);
                        go(-1);
                    }
                    //clear message buffer
                    
                    // now update array as linked list
                    
                repaint();    
           
        }
        
        
        
        public int getTabHeight()
        {
            return tabHeight;
        }
        
        public int getSelectedTab()
        {
            return selectedTab;
        }
        
        public String getSelectedTabId()
        {
            return tabs.elementAt(selectedTab).toString();
        }
        
        public String getLastTabId()
        {
            return tabs.elementAt(tabs.size()-1).toString();
        }
        
        public int getLastTabIndex()
        {
            return tabs.size()-1;
        }
        
         public int getTotalTabs()
        {
            return tabs.size();
        }
         
         public String getTabId(int index)
        {
            if(tabs.size()-1<index)
            {
                return null;
            }
            else
            {
                return tabs.elementAt(index).toString();
            }
        }
         
         public boolean tabExists(String value)
         {
             boolean returnval=false;
             for(int i=0; i<tabs.size();i++)
            {
                if(tabs.elementAt(i).equals(value))
                {
                           returnval=true;
                           break;
                }
            }
             return returnval;
             
         }
        
        public int getTabIndex(String id)
        {
            int returnVal=-1;
            for(int i=0; i<tabs.size(); i++)
            {
                if(tabs.elementAt(i).equals(id))
                {
                    returnVal=i;
                    break;
                }
            }
            return returnVal;
        }
        
        public Enumeration getTextLines(String id)
        {
            int index=getTabIndex(id);
            
            return values[index].elements();
        }
        
        public int getTotalLines(int index)
        {
           
            
            return values[index].size();
        }
        
        public void removeAllLines(int index)
        {
           
            
           values[index].removeAllElements();
        }
        
        public void updateText(String text,String id)
        {
            int index=getTabIndex(id);
            //System.out.println(" index is "+index);
            if(index!=-1)
            {
               values[index].addElement(text);
            }
            repaint();
            
        }
        
        public void updateText(String text,int index)
        {
            
            //System.out.println(" index is "+index);
            if(index!=-1)
            {
               values[index].addElement(text);
            }
            repaint();
        }
        
         public void updateUsers(Vector user,String id)
        {
            int index=getTabIndex(id);
            //System.out.println(" index is "+index);
            if(index!=-1)
            {
               values[index]=user;
               
            }
            repaint();
        }
         
         public void updateUsers(Vector user,int index)
        {
            //int index=getTabIndex(id);
            //System.out.println(" index is "+index);
            if(index!=-1)
            {
               values[index]=user;
               
            }
            
            
            repaint();
            
        }
         
         
         public Vector getVector(int index)
        {
            //int index=getTabIndex(id);
            //System.out.println(" index is "+index);
            if(index!=-1)
            {
               return values[index];
               
            }
            else
            {
                return null;
            }
            
             
        }
        
        
	
	public void paint(Graphics g)
	{
		int currentX = - viewportX;
                
		g.setClip(0, 0, viewportWidth, tabHeight);
		
		g.setColor(background);
		g.fillRect(0, 0, viewportWidth, tabHeight);
		if(tabs.size()>0)
                {
                    
                   
                    g.setColor(0,0,0);
                    //g.drawString(" Total Tabs "+tabs.size(),10,10,Graphics.LEFT | Graphics.TOP);
                    
                    for(int i = 0; i < tabs.size(); i++)
                    {       
                            int color;
                            if(i==selectedTab)
                            {
                                
                                color=bgFocusedColor;
                                removeNotify(i);
                                
                            }
                            else if(isNotified(i))
                            {
                               color=notifiedColor;
                               
                            }
                            else
                            {
                                color=bgColor;
                            }
                            g.setColor(color);                            
                            
                            String tabText="";
                            if(tabs.elementAt(i).toString().length()>4)
                            {
                                tabText=tabs.elementAt(i).toString().substring(0,3)+"..";
                            }
                            else
                            {
                                tabText=tabs.elementAt(i).toString();
                            }
                             tabText=(i==selectedTab)?tabs.elementAt(i).toString():tabText;
                            
                            g.fillRoundRect(currentX, 0, tabsWidth[i], tabHeight + cornerRadius, 2 * cornerRadius, 2 * cornerRadius);
                            
                            
                            g.setColor(i == selectedTab ? foreFocusedColor : foreColor);
                            g.setFont(font);
                            g.drawString(tabText, currentX + cornerRadius + padding, cornerRadius + padding, Graphics.LEFT | Graphics.TOP);

                            currentX += tabsWidth[i] + margin;
                    }
                    g.setClip(0, 0, viewportWidth, tabHeight+5);
                    g.setColor(0x84DAF3);
                    g.fillRect(0, tabHeight, NepalMessanger.dimension.getScreenWidth(),10 );
                            
                    
                }
	}
	
	
	
	
}
