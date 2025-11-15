/*
 * PublicVars.java
 *
 * Created on July 30, 2009, 1:02 PM
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

/*
 *
 * @author Sagar Devkota
 */
import java.util.*;
import javax.microedition.lcdui.*;
public class PublicVars {
    
    /** Creates a new instance of PublicVars */
   public static NepalMessanger mainMidlet;
   public static ircClient ircClient;
   public static String server;
   public static String port;
   public static String channel;
   public static String welcomeMessage="Welcome to mGuff Nepal Messanger|Get More Update at messanger.infopokhara.com|Send your feedback at sagarda7@yahoo.com";
   public static TabMenuCanvas mainScreen;
   public static boolean showalert;

   
   
 public static Vector[] linkListUpdate(int pos,Vector[] array)
 {
     int start=0;
     Vector[] newv=new Vector[array.length-1];
     for(int i=0; i<newv.length; i++)
     {
         if(i<pos)
         {
             newv[i]=array[i];
         }
         else
         {
             newv[i]=array[i+1];
         }
                 
     }
     
     return newv;
 }   
   
    public static String[] Split(String splitStr, String delimiter) {  
     StringBuffer token = new StringBuffer();  
     Vector tokens = new Vector();  
     // split  
     char[] chars = splitStr.toCharArray();  
     for (int i=0; i < chars.length; i++) {  
         if (delimiter.indexOf(chars[i]) != -1) {  
             // we bumbed into a delimiter  
             if (token.length() > 0) {  
                 tokens.addElement(token.toString());  
                 token.setLength(0);  
             }  
         } else {  
             token.append(chars[i]);  
         }  
     }  
     // don't forget the "tail"...  
     if (token.length() > 0) {  
         tokens.addElement(token.toString());  
     }  
     // convert the vector into an array  
     String[] splitArray = new String[tokens.size()];  
     for (int i=0; i < splitArray.length; i++) {  
         splitArray[i] = tokens.elementAt(i).toString();  
     }  
     return splitArray;  
 }  
   

     public static String[] getTextRows(String text, Font font, int width) {
    
        String[] s_lines=PublicVars.Split(text,"|");
         //will contain text rows
        Vector rowsVector = new Vector();
        
        for(int l=0; l<s_lines.length;l++)
        {
            char spaceChar = ' ';

           

            //will contain current row text
            StringBuffer currentRowText = new StringBuffer();

            //indexes used to split text words
            int prevIndex = 0;
            int currIndex = s_lines[l].indexOf(spaceChar);

            if(currIndex == -1)
                    currIndex = s_lines[l].length();

            //will hold widths of current row and token
            int rowWidth = 0;
            int tokenWidth = 0;

            //width of a single whitespace
            int whitespaceWidth = font.stringWidth(" ");

            //current text token
            String currentToken = null;

            while (currIndex != -1) {
                    //get the current token
                    currentToken = s_lines[l].substring(prevIndex, currIndex);


                    //get the width of current token..
                    tokenWidth = font.stringWidth(currentToken);

                    //..and update row width
                    rowWidth += tokenWidth;

                    //if row is not empty, add the whitespace width too
                    if (currentRowText.length() > 0) {
                            rowWidth += whitespaceWidth;
                    }





                    //if new row width is bigger than max width, and previous row is not empty
                     if (currentRowText.length() > 0 && rowWidth > width) {
                            //add current row text to rows Vector

                          // System.out.println(" Break index "+breakIndex+" curremtRow "+currentRowText.toString());

                          //rowsVector.addElement(currentRowText.toString());

                                rowsVector.addElement(currentRowText.toString());




                            //reinitialize current row with current token
                            currentRowText.setLength(0);
                            currentRowText.append(currentToken);

                            //and update current row width
                            rowWidth = tokenWidth;
                    } else {
                            //if current row is not empty, add a whitespace
                            if (currentRowText.length() > 0)
                                    currentRowText.append(spaceChar);

                            //and then add current token
                            currentRowText.append(currentToken);

                    }


                    //check if text is ended
                    if (currIndex == s_lines[l].length())
                            break;

                    //update indexes
                    prevIndex = currIndex + 1;

                    currIndex = s_lines[l].indexOf(spaceChar, prevIndex);

                    if (currIndex == -1)
                            currIndex = s_lines[l].length();
            }

            //finally append current row, if not empty
            if (currentRowText.length() > 0) {
                    //System.out.println(currentRowText.toString());

                    rowsVector.addElement(currentRowText.toString());

            }

           
        }
	//Convert our rows vector to a String array
	String[] rowsArray = new String[rowsVector.size()];
 
	rowsVector.copyInto(rowsArray);
 
	return rowsArray;
}
   
 public static String replace(String str, char pattern, String replace) {
        int s = 0;
        int e = 0;
        StringBuffer result = new StringBuffer();
    
        while ((e = str.indexOf(pattern, s)) >= 0) {
            result.append(str.substring(s, e));
            result.append(replace);
            s = e+1;
        }
        result.append(str.substring(s));
        return result.toString();
    }
 


   
}
