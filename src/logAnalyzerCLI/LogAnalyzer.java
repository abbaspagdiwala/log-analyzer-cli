package logAnalyzerCLI;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class LogAnalyzer {

    public static void main(String[] args) {
    	
    	if(args.length!=1)
    	{
    		System.out.println("Usage: java logAnalyzerCLI.LogAnalyzer <log-file>");
    		return;
    	}
    	
    	String fileName = args[0];
    	List<String> errorMessages = new ArrayList<>();
    	int totalLines = 0;
    	
    	try (BufferedReader br = new BufferedReader(new FileReader(fileName));){
			String line;
			while((line = br.readLine())!=null)
			{
				totalLines++;
				processLine(line,errorMessages);
			}
			
			printReport(fileName, totalLines, errorMessages);
		} 
    	
    	catch(FileNotFoundException ex)
    	{
    		 System.out.println("File not found: " + ex.getMessage());
    	}
    
		 catch (IOException e) {
			
			 System.out.println("Error reading file: " + e.getMessage());
		}
    }
    
    public static void processLine(String line, List<String> errorMessages)
    {	
    	line = line.trim();
    	if(line.isEmpty()) return;
    	
    	if(line.startsWith("[ERROR]"))
    	{
    		String message = line.substring(7).trim();
    		
    		if(!message.isEmpty())
    		{
    			errorMessages.add(message);
    		}
    	}
    }
    
    public static void printReport(String fileName, int totalLines, List<String> errorMessages)
    {
    	System.out.println("---- Log Analysis Report ----");
    	System.out.println("File Name : "+fileName);
    	System.out.println("Total Lines Processed : "+totalLines);
    	System.out.println("Total ERROR Count : "+errorMessages.size());
    	System.out.println();
    	
    	if(errorMessages.isEmpty())
    	{
    		System.out.println("No error messages found");
    	}
    	else
    	{
    		System.out.println("Error Messages : ");
    		for(int i=0; i< errorMessages.size(); i++)
    		{
    			System.out.println((i+1)+"."+errorMessages.get(i));
    		}
    	}
    	
    	System.out.println("--------------------------------------");
    }
}
