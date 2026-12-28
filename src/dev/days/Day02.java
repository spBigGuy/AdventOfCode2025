package dev.days;

import dev.reader.TextReader;
import dev.util.OutputMaker;

public class Day02 extends Day{
	private int day = 2;
	private String full;
	private String[] lines;

	@Override
	public void doPart1(boolean test) {
		int part = 1;
		try {
			full = TextReader.readTextFile(test, day, part);
		} catch (Exception e) {
			e.printStackTrace();
			return;
		}
		lines = full.split(",");
		long sum = 0;
		String[] parts;
		String a,b;
		for(String line : lines) {
			parts = line.split("-");
			a = parts[0];
			b = parts[1];
			if(a.startsWith("0") || b.startsWith("0")) 
				continue;
			for(long i = Long.parseLong(a );i <= Long.parseLong(b);i++ ) {
				if(!isValid( String.valueOf(i) )) {
					sum+= i;
				}
			}
		}
		OutputMaker.outputResult(test, day, part, sum);
	}

	@Override
	public void doPart2(boolean test) {
		int part = 1;
		try {
			full = TextReader.readTextFile(test, day, part);
		} catch (Exception e) {
			e.printStackTrace();
			return;
		}
		lines = full.split(",");
		long sum = 0;
		String[] parts;
		String a,b;
		for(String line : lines ) {
			parts = line.split("-");
			a = parts[0];
			b = parts[1];
			if(a.startsWith("0") || b.startsWith("0")  ) {
				continue;
			}
			for(long i = Long.parseLong(a) ; i <= Long.parseLong(b) ;i++ ) {
				
				if( !isValidP2(String.valueOf(i)) ) {
                    sum += i;
				}
				
			}
			
		}
		OutputMaker.outputResult(test, day, part, sum);
	}
	private boolean isValidP2(String s) {
		char[] chars = s.toCharArray();
		char[] segChars;
		int index;
		Outer:
		for(int delta = 1; delta <= chars.length/2; delta++) {
			index = 0;
			segChars = s.substring(0,delta).toCharArray();
			for(int i = 0; i < chars.length ;i++) {
				if(index >= segChars.length ) {
					index = 0;
				}
				if( chars[i] !=  segChars[index] ) {
					continue Outer;
				}
				index++;
			}
			if(index != segChars.length) {
				continue;
			}
			return false;
		}
		
		return true;
	}
	
	private boolean isValid(String s) {
		if(s.startsWith("0")) {
			return false;
		}
		else if(s.substring(0, s.length()/2).equals(s.substring(s.length()/2)) ) {
			return false;
		}
		return true;
	}
}
