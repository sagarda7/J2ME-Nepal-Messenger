// irc client 
//author @ sagar devkota
import javax.microedition.midlet.*;
import javax.microedition.io.*;
import javax.microedition.lcdui.*;
import java.io.*;
import java.util.*;


public class ircClient 
{
	public String host;
        public String port;
        public String nick;
        public String user;
        public String channel;
        private StreamConnection sc;
        private InputStream is;
        public DataInputStream dis;
        public OutputStream os;
        public String serverAddress;
        public StringBuffer sb;
        
       // define GUI components
        private Display myDisplay = null;
        private Form resultScreen;
        private StringItem resultField,results;
        public boolean threadStop=false;
        private Command cmdShowUsers,cmdClose;
        private List userList;
        private String sHost,sNick;
        private Vector users;
        public String sChannel;
        public TabMenuCanvas mainScreen;
        boolean isConnected=false;
          public ircClient(String host,String port,String nick,String channel)
          {
              this.host=host;
              this.nick=nick;
              this.user=user;
              this.port=port;
              this.channel=channel;
              
              users=new Vector();
              
              
              serverAddress="socket://"+host+":"+port;
             
              
              
              //create main canvas
              mainScreen=PublicVars.mainScreen;
              //PublicVars.mainScreen=mainScreen;
              

              
          }
		  
		  
		 
          
          
          
          public void connect()
          {
              // System.out.println(serverAddress);
              //Display.getDisplay(PublicVars.mainMidlet).setCurrent(mainScreen);
               mainScreen.menu.updateText("Connecting to "+host,0);
               mainScreen.menu.updateText("Users",1);
               
               
               PublicVars.showalert=true;
               try {
                         mainScreen.menu.updateText("ready to open........",0);
                         sc = (StreamConnection)Connector.open(serverAddress,Connector.READ_WRITE);
                         //mainScreen.menu.updateText("after open",0);
                         //System.out.println("Hi");
                         sb = new StringBuffer();
                         mainScreen.menu.updateText("connected.........",0);
                         if(sc!=null)
                         {
						  
                             isConnected=true;
                             os = sc.openOutputStream();
                             os.flush();
                             os.write(("NICK "+nick+ "\r\n").getBytes());
							 os.flush();
                             os.write(("USER "+nick+ " "+nick+"Guff "+nick+"Guff:0/0:Guff Messanger\r\n").getBytes());
							 os.flush();
                             os.write(("JOIN #"+channel+"\r\n").getBytes());
                             os.flush();
                            runirc();
                             
                         }
                         
                     }
                    catch(IOException e)
                    {
                        
                        mainScreen.menu.updateText("Connection Error........."+e.toString(),0);
                        isConnected=false;
                                          
                    }
                
              
                    
                                
                                  
                           
                    
                    
          }
          
          
          
          
          
          public void runirc()
          {
              
              //connect();
              //mainScreen.menu.updateText("Reading Starts...",0);
              try
              {
                if(threadStop==false)
                 {
				 //mainScreen.menu.updateText("inside threadstop...",0);
                     
                     //System.out.println("Inside Irc Thread");
                     // while(isConnected==true) //check if connection is available
                      //{
                          //try{Thread.sleep(500);} catch(InterruptedException e){}
                          try{
                              is = sc.openInputStream();
                             //dis=new DataInputStream(is);  
                                int c = 0;
                                int x=0;
                               //mainScreen.menu.updateText("before while..",0);
                               while ((c = is.read()) != -1) {
							   
                                 //sb.append((Utils.readLine(is)));
                                   //System.out.print(" "+(char)c);
                                   sb.append((char) c);
                                    //resultField.setText("Reading Wait.."+(char)c);
                                   if((char) c=='\n' || (char) c=='\r')
                                   {
                                        //mainScreen.menu.updateText(" "+sb.toString(),0);
                                        
                                            String[] arrData;
                                            String[] arrWords;
                                            String[] arrParam;



                                            arrData=PublicVars.Split(sb.toString(),"\n");
                                             sb.delete(0,sb.length());
                                             //results.setText("Tot Lines "+arrData.length);
                                             //updateNick();
                                             
                                             
                                           
                                            for(int i=0; i<arrData.length;i++)
                                            {
                                                arrWords=PublicVars.Split(arrData[i]," ");
                                                arrParam=PublicVars.Split(arrData[i],":");
                                                try{
                                                   // results.setText(arrWords[1]+" param "+arrParam[1]);
                                               
                                                       if(arrWords[0].toUpperCase().equals("PING"))
                                                        {
                                                            os.write(("PONG :"+arrParam[0]+"\r\n").getBytes());
                                                            os.flush();

                                                        }
                                                        int REPLY=0;
                                                        try
                                                        {
                                                            REPLY=Integer.parseInt(arrWords[1]);
                                                        }
                                                        catch(NumberFormatException nex)
                                                        {
                                                            
                                                        }
                                                        catch(StringIndexOutOfBoundsException se)
                                                        {
                                                            
                                                        }
                                                        
                                                       switch(REPLY)
                                                       {
                                                            case 001: //welcome
                                                            mainScreen.menu.updateText("Connected To "+ PublicVars.server +" server ",0);
                                                            updateNick();
                                                            break;

                                                            case 002:
                                                            mainScreen.menu.updateText("The host is mobile@"+ PublicVars.server,0);
                                                            updateNick();
                                                            break;

                                                            case 403:
                                                            mainScreen.menu.updateText("Join ! No such Channel",0);
                                                            break;

                                                            case 251:
                                                            mainScreen.menu.updateText("User Info>"+arrParam[2],0);
                                                            break;
                                                            
                                                            case 433:
                                                            mainScreen.menu.updateText("Nick Already Exists,Close and choose another nick",0);
                                                            break;
                                                            
                                                            case 404:
                                                            mainScreen.menu.updateText("You are not authorized in this mode (+v) mode is required",0);
                                                            break;

                                                            case 353:
                                                                //System.out.println(arrParam[1]);
                                                           
                                                                String[] user =PublicVars.Split(arrParam[1]," ");
                                                                sChannel=arrWords[4];
                                                           
                                                                    
                                                                   for(int a=0; a<user.length;a++)
                                                                    {
                                                                       if(user[a].equals("\n") || user[a].equals("\r") || user[a].equals(null))
                                                                       {
                                                                           //nothing
                                                                           
                                                                       }
                                                                       else
                                                                       {
                                                                           if(user[a].length()>0)
                                                                           {
                                                                               if(!mainScreen.menu.getVector(1).contains(user[a]))
                                                                               {
                                                                                        users.insertElementAt(user[a],0);
                                                                                  
                                                                               }
                                                                               else
                                                                               {
                                                                                   
                                                                               }
                                                                               
                                                                               
                                                                           }
                                                                       }

                                                                    }
                                                                    mainScreen.header.setRigthTopText("["+users.size()+" Users]");
                                                                   mainScreen.menu.updateUsers(users,1);
                                                               
                                                            

                                                              
                                                                
                                                           //mainScreen.menu.updateText("Total Users "+users.size(),0);
                                                           break;


                                                        }
                                                   
                                               
                                                           if(arrWords[1].equals("MODE"))
                                                           {
                                                            getNick(arrWords[0]);
                                                           mainScreen.menu.updateText( sNick + " sets mode "+arrParam[1],0);

                                                            updateNick();
                                                           }  
                                                       
                                                       if(arrWords[1].equals("JOIN"))
                                                           {
                                                            getNick(arrWords[0]);
                                                            mainScreen.menu.updateText( sNick + " Joins the channel ",0);

                                                            updateNick();
                                                           }  
                                                       if(arrWords[1].equals("QUIT"))
                                                           {
                                                            getNick(arrWords[0]);
                                                            
                                                             try{
                                                                 mainScreen.menu.values[1].removeElement(sNick);
                                                             }
                                                             catch(Exception ex)
                                                             {
                                                                 
                                                             }
                                                             
                                                            mainScreen.menu.updateText( sNick + " Quits  #"+PublicVars.channel,0);
                                                             if(mainScreen.menu.tabExists(sNick))
                                                             {
                                                                    mainScreen.menu.updateText( sNick + " Quits  #"+PublicVars.channel,sNick);
                                                             }

                                                            updateNick();
                                                           } 
                                                       
                                                       if(arrWords[1].equals("PART"))
                                                           {
                                                            getNick(arrWords[0]);
                                                            mainScreen.menu.updateText( sNick + " left the channel ",0);
                                                             try{
                                                                 mainScreen.menu.values[1].removeElement(sNick);
                                                             }
                                                             catch(Exception ex)
                                                             {
                                                                 
                                                             }
                                                            updateNick();
                                                           }  
                                                       
                                                       if(arrWords[1].equals("PRIVMSG"))
                                                           {
                                                            
                                                           try
                                                           {
                                                                getNick(arrWords[0]);
                                                                String sender=sNick;
                                                                sNick="<"+sNick+">";

                                                                //System.out.println(arrWords[2].substring(0,1));
                                                                byte temp;
                                                                String message="";
                                                                for(int t=0; t<arrParam[1].length();t++)
                                                                {
                                                                    temp=(byte)arrParam[1].charAt(t);
                                                                    if(temp>31 && temp<127)
                                                                    {
                                                                        message +=(char)temp;
                                                                    }
                                                                }
                                                                
                                                                
                                                                if(arrWords[2].substring(0,1).equals("#"))
                                                                {
                                                                   mainScreen.menu.updateText("<"+sNick+arrParam[1],0);

                                                                }
                                                                else if(arrWords[2].equals(this.nick))
                                                                {
                                                                   if(mainScreen.menu.tabExists(sender))
                                                                   {
                                                                       mainScreen.menu.addNotify(sender);
                                                                        mainScreen.menu.updateText("<"+sNick+message,sender);

                                                                   }
                                                                   else
                                                                   {
                                                                       mainScreen.menu.add(sender);
                                                                       mainScreen.menu.pack();
                                                                       mainScreen.menu.updateText("<"+sNick+message,sender);

                                                                   }
                                                                }
                                                                {

                                                                }
                                                               
                                                           }
                                                            catch(ArrayIndexOutOfBoundsException ae)
                                                            {
                                                                
                                                            }
                                                           catch(StringIndexOutOfBoundsException se)
                                                           {
                                                               
                                                           }
                                                             
                                                           }  

                                                            if(arrWords[1].equals("NICK"))
                                                           {
                                                                try
                                                                {
                                                                    getNick(arrWords[0]);

                                                                    mainScreen.menu.updateText( sNick + " Changes nick to "+arrWords[2],0);

                                                                    updateNick();
                                                                }
                                                                catch(Exception e)
                                                                {
                                                                    
                                                                }
                                                           }  
                                                           mainScreen.paintUpdate();
                                                           
                                                        } 
                                                 
                                                catch(ArrayIndexOutOfBoundsException ae)
                                                {
                                                
                                                }


                                                //here bata remove gareko hai*/
                                           
                                                
                                            }
                                           
                                    
                                    
                                    }
                                   
                                       if(mainScreen.menu.getTotalLines(0)>20)
                                       {
                                           try{
                                           mainScreen.menu.removeAllLines(0);
                                           }
                                           catch(Exception ae)
                                           {
                                               
                                           }
                                           mainScreen.menu.updateText("Wel Come to chat system@Nepal Messanger",0);
                                       }
                                   
                                   } //end while(ch=is.read)
                                System.out.println("No data to read");
                                
                            }   
                            catch(Exception ex)
                            {
                                 mainScreen.menu.updateText("Error Ops "+ex.toString(),0);
                            }
                     
                        //}
                      
                       mainScreen.menu.updateText("Nothing to read ",0);
                       //th.sleep(1000);     
                   }
                }
                catch(Exception ex)
                {
                   mainScreen.menu.updateText("Error thread "+ex.toString(),0);
                }
            mainScreen.menu.updateText("at the end...",0);    
       }
   
          
          
  
                
                
  
 
  public void getNick(String sWord)
  {
      int a;
      a = sWord.indexOf("!");
      
      if(a!=-1)
      {
          sNick=sWord.substring(1,a);
          //System.out.println("Nick "+sNick+" Sends message");
          sHost=sNick;
      }
      
      
  }
  
  public void updateNick()
  {
      
      try
      {
       
       
       os.write(("NAMES #"+channel+"\r\n").getBytes());
       os.flush();
      }
      catch(IOException x)
      {
          
      }
      // os.flush();
      
      
  }

   
}
