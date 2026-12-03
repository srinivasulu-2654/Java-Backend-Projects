package com.kodewala.Exception3;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class FileReaderPractice {
	
	public void readFile() {
		
		String fileName = "C:\\Users\\srini\\Documents\\Java Backend Course Full - Kodewala"
				+ "\\Revision\\ExceptionHandling\\src\\com\\kodewala\\Exception3\\sales_data.txt";
		
		try {
			BufferedReader br = new BufferedReader(new FileReader(fileName));
			String line;
			
			while((line = br.readLine()) != null) {
				
				String lineArray[] = line.split(",");
				String city = lineArray[3];
				if(city.equals("Chennai")){
					System.out.println(line);
				}
			}
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		catch (IOException e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args)
	{
		FileReaderPractice fileReader = new FileReaderPractice();
		fileReader.readFile();
	}
}
