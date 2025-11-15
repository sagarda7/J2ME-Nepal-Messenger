import java.io.*;
import javax.microedition.midlet.*;
import javax.microedition.rms.*;

public class ArrayStore
{
  private RecordStore rs = null;
  static final String RECORD_STORE = "rmstest";

  public ArrayStore()
  {
    
  }

  
  
  /* Open RMS with filename */
  public void open()
  {
    try
    {
      rs = RecordStore.openRecordStore(RECORD_STORE, true );
    }
    catch (Exception e)
    {}
  }    

  /* Close RMS*/
  public void close()
  {
    try
    {
      rs.closeRecordStore();
    }
    catch (Exception e)
    {}
  }
  
  /* Delete RMS with filename*/
  public void delete()
  {
    if (RecordStore.listRecordStores() != null)
    {
      try
      {
        RecordStore.deleteRecordStore(RECORD_STORE);
      }
      catch (Exception e)
      {}
    }      
  }

  /* Write String data with id assigned to each data*/
  public void writeData()
  {
    
    writeStream("1");
  }

  /* Write data to RMS */
  public void writeStream(String data)
  {
    try
    {
      
      byte[] record=data.getBytes();
      
      
        
        // Add record data to recordstore
        rs.addRecord(record, 0, record.length);      
        
    }
    catch (Exception e)
    {}
  }

  /* Read data from recordstore*/
  public boolean isRegistered()
  {
      int exists=0;
    try
    {
      

        exists=rs.getNumRecords();    
       
      
    }      
    catch (Exception e)
    {}
    
    if(exists>0)
      {
        return true;
      }
    else
    {
        return false;
    }
  }
}