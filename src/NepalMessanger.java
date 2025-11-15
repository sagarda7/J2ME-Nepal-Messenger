/*
 * TabMenu.java
 *
 * Created on August 2, 2009, 6:37 PM
 */

import javax.microedition.midlet.*;
import javax.microedition.lcdui.*;
import java.io.IOException;
import java.io.IOException;
import java.io.InputStream;

import javax.microedition.io.Connector;
import javax.microedition.io.StreamConnection;
import javax.microedition.io.HttpConnection;
import javax.microedition.io.*;
import java.io.*;
/**
 *
 * @author  Sagar Devkota
 * @version
 */
public class NepalMessanger extends MIDlet implements CommandListener {
  private Command exit, start;
  private Display display;
  private Form form;
  private TextField txtserver;
  private TextField txtport;
  private TextField txtchannel;
  private TextField txtNick;
  private ircClient client=null;
  private Splash sp;
  private TabMenuCanvas mainScreen;
  String url = "http://messanger.infopokhara.com/register.php";
  private TextField uname;
  private TextField email;
  private Form frmRegister;
  public static String request=null;
  public static String[] response=new String[2];
  private Command reg;
  private String[] config=null;
  public static Gauge pro=new Gauge("Please Wait.",false,100,0);
  Form waitfrm=new Form("Registering");
    ArrayStore ar;
    boolean isRegistering=false;
  
    public static Dimension dimension;
    
    public NepalMessanger()
    {
        display = Display.getDisplay(this);
        exit = new Command("Exit", Command.EXIT, 1);
        start = new Command("Start", Command.OK, 0);
        reg=new Command("Register", Command.OK, 0);
        form = new Form("Type your Nick Name");
        frmRegister=new Form("New Register");
        frmRegister.addCommand(reg);
        frmRegister.setCommandListener(this);
        uname=new TextField("Name","",50,TextField.ANY);
        email=new TextField("Email","",50,TextField.EMAILADDR);
        frmRegister.append(uname);
        frmRegister.append(email);
        
        
        
        
        form.addCommand(exit);
        form.addCommand(start);
        form.setCommandListener(this);
        PublicVars.mainMidlet=this;
        txtserver=new TextField("Server","irc.aseanchat.net",50,TextField.ANY);
        txtport=new TextField("Port","7000",5,TextField.NUMERIC);
        txtchannel=new TextField("Channel","nepal",20,TextField.ANY);
        txtNick=new TextField("Nick Name","",20,TextField.ANY);
        form.append(txtNick);
        //form.append(txtserver);
        //form.append(txtport);
        //form.append(txtchannel);
        Splash sp;
        
        
    }
    public void startApp() {
        dimension=new Dimension(Display.getDisplay(this));
        PublicVars.mainMidlet=this;
        
       
        
        ar=new ArrayStore();
        ar.open();
        if(ar.isRegistered())
        {
            Thread ht=new Thread(){
                public void run()
                {
                  try {

                      response=getViaHttpConnection(url);
                      
                      PublicVars.welcomeMessage=response[0];
                      
                    } catch (Exception e) {
                      PublicVars.welcomeMessage=e.toString();
                    }
                }
                
            };
            ht.start();
              
              
            ar.close();
            sp=new Splash(display,form);
            display.setCurrent(sp);
			
            
        }
        else
        {
            sp=new Splash(display,frmRegister);
            display.setCurrent(sp);
            isRegistering=true;
        }
        
        
        
    }
    
    public void pauseApp() {
    }
    
    public void destroyApp(boolean unconditional) {
    }
    
    public void commandAction(Command command, Displayable displayable) 
  {
    if (command == exit) 
    {
      destroyApp(false);
      notifyDestroyed();
    }
    else if (command == start) 
    {
        if(txtNick.getString().length()>0)
        {
            
            
             
            mainScreen=new TabMenuCanvas();
            PublicVars.mainScreen=mainScreen;
            Thread mt=new Thread()
            {
                public void run()
                {
                     
                    display.setCurrent(mainScreen);
                }
            };
            mt.start();
            
			
			/*client=new ircClient(txtserver.getString(),txtport.getString(),txtNick.getString(),txtchannel.getString());
            PublicVars.ircClient=client;
			Thread at=new Thread()
			{
				public void run(){
					client.connect();
				}
			};
			at.start();
                 */
                        
            //client.connect();
            //System.out.println(response[1]);
            
           //mainScreen.menu.updateText(response[1]+"",0);
            
           
           try{
           
                  if(response[1]!=null)
                    {
                        
                        //System.out.println("Manual");
                        
			
                        String[] hostInfo=PublicVars.Split(response[1],"|");
                        PublicVars.server=hostInfo[0];
                        PublicVars.port=hostInfo[1];
                        PublicVars.channel=hostInfo[2];
                        client=new ircClient(hostInfo[0],hostInfo[1],txtNick.getString(),hostInfo[2]);
                        
                    }
                    else
                    {
                        
                        PublicVars.server=txtserver.getString();
                        PublicVars.port=txtport.getString();
                        PublicVars.channel=txtchannel.getString();
                        
                        client=new ircClient(txtserver.getString(),txtport.getString(),txtNick.getString(),txtchannel.getString());
                        //System.out.println("auto");
                        
                    }
           }
           catch(Exception ex)
           {
               // anyway j bhaye pani connect ta garnu paryo lets try manually
                        PublicVars.server=txtserver.getString();
                        PublicVars.port=txtport.getString();
                        PublicVars.channel=txtchannel.getString();
                        
                        client=new ircClient(txtserver.getString(),txtport.getString(),txtNick.getString(),txtchannel.getString());
               
           }
          
                    PublicVars.ircClient=client;
           
            
            
            
            Thread it=new Thread()
            {
                public void run()
                {
					
                      client.connect();          
                }
            };
            it.start();
            
           
           
           
            
        }
        else
        {
            Alert alert=new Alert("Error","Please Type Your Nick and click Start",null,AlertType.ERROR);
            alert.setTimeout(1000);
            display.setCurrent(alert);
        }
        //irc.join();
        
       }
    else if (command == reg) 
    {
       // System.out.println(uname.getString());
        if(uname.getString().length()>0 && email.getString().length()>0)
        {
            
           try{
                
                char space=' ';
                
                request="uname="+uname.getString()+"&email="+email.getString();
                request=PublicVars.replace(request,space,"%20");
                //System.out.println(request);
                
               
               
                
                Thread rt=new Thread()
                {
                    public void run()
                    {
                        try{
                                response=getViaHttpConnection("http://messanger.infopokhara.com/register.php?"+request);
                                if(response[0].equals("ERROR"))
								{
									PublicVars.welcomeMessage=response[0]+"! Could Not Register! Later You will be asked again | Thank You, Sagar Devkota";
						
								}
								else
								{
                                        display.setCurrent(form);
                                        PublicVars.welcomeMessage="Success !"+response[0];
										ar.writeData();
										ar.close();
                                       
                                        
								}
                        }
                        catch(IOException ie)
                        {
                            PublicVars.welcomeMessage="Error Exception : Could Not Register! Later You will be asked again";
                        }
                        
                                
				
                    }
                };
                rt.start();
                
                                
                
                
                
                               
                
            }
				catch(Exception ex)
           {
                PublicVars.welcomeMessage="Error Exception : Could Not Register! Later You will be asked again";
                System.out.println(ex.toString());
            }
        }
        else
        {
              Alert alert=new Alert("Error","Please Type Your Name and Email",null,AlertType.ERROR);
                alert.setTimeout(1000);
                display.setCurrent(alert);
        }
    }
  }
    
    
    String[] getViaHttpConnection(String url) throws IOException {
                HttpConnection c = null;
                InputStream is = null;
              StringBuffer str = new StringBuffer();
              
              
              
              if(isRegistering)
              {
                  waitfrm.append(pro);
             
              pro.setLayout(Gauge.LAYOUT_VCENTER);
                  Thread wait=new Thread()
                   {
                       public void run()
                       {

                           display.setCurrent(waitfrm);

                       }
                   };
                   wait.start();
              }
               
              try {
                  c = (HttpConnection)Connector.open(url);



                // Getting the InputStream will open the connection
                // and read the HTTP headers. They are stored until
                // requested.
                is = c.openInputStream();
 
            
 
                // Get the length and process the data
                
             int len = (int)(c.getLength());
              //pro.setMaxValue(100);
                progress p=new progress();
                
                Thread t=new Thread(p);
                 t.start();
           
            
             int ch;
             while ((ch = is.read()) != -1) {
                 str.append((char)ch);
                 if(isRegistering)
                 {
                   
                       
                    
                    // pro.setLabel((int)(completed/len*100)+"%");
                    
                 }
                 
             }
             
          } finally {
          if (is != null)
              is.close();
          if (c != null)
              c.close();
        }
          isRegistering=false;
          
          
        return PublicVars.Split(str.toString(),":");
    }
    
     
    
}


class progress extends Thread
{
   

  
    
    public void run()
    {
        
        while(true)
        {
             try
                {
                    Thread.sleep(100);
                }
                catch(InterruptedException x)
                {
                }
            for(int i=1; i<=100; i++)
            {
                NepalMessanger.pro.setValue(i);
                 NepalMessanger.pro.setLabel("Registering..");
               
                
              }
            }
        }
    
    
    }

