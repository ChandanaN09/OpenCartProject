package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {

//DataProvider 1

@DataProvider(name="LoginData")

public String[][] getData() throws IOException
{
	String path=".\\testData\\OpenCart_LoginData.xlsx";//taking xl file from testData
	
	ExcelUtility xlutil=new ExcelUtility(path); //creating an object for XLUtility
	
	int totalrows=xlutil.getRowCount("Sheet1");//no of rows and cols
	int totalcols=xlutil.getCellCount("Sheet1",1);//1=row num
	
	String logindata[][]=new String[totalrows][totalcols];//created for two dimension array which can store


      for(int i=1;i<=totalrows; i++) { //1 //read the data from xl storing in two deminsional array
    	  for(int j=0;j<totalcols; j++) //0 i is rows j is col
    	  {
    	  logindata[i-1][j]= xlutil.getCellData("Sheet1",i,j); //1,0
    	  }//array index is 1 so there i and in row wanna use same col so i-1
    	  }
      return logindata;//returning two dimension array
      
      
      
      //dataproviders can be added here if have more
      
}}