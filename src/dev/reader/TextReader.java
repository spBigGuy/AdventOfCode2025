package dev.reader;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class TextReader {
	public static String readTextFile(boolean test, int day, int part) throws FileNotFoundException, IOException {
		// creates the filepath
		File fn = new File("");
		String dayEnd;
		if(day < 10) {
			dayEnd = "0" + day;
		}
		else {
			dayEnd = "" + day;
		}
		String path = fn.getAbsolutePath() + File.separator + "res" + File.separator + "Day"+ dayEnd
				+ File.separator;
		if(test) {
			path += "test";
		}
		path += "Part" + part + ".txt";
		
		String s = "";
		try(BufferedReader br = new BufferedReader(new FileReader( path))){
			s =br.readAllAsString();
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return s;
	}
	
	public static String[] getLinesFromTextFile(boolean test, int day, int part) throws FileNotFoundException, IOException {
		String full = readTextFile(test, day, part);
		String[] lines = full.split("\n"); 
		stripLines(lines);
		return lines;
	}
	
	public static void stripLines(String[] lines) {
		for(int i = 0; i < lines.length; i++) {
			lines[i] = lines[i].strip();
		}
	}
}
