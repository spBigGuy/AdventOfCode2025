package dev.days;

import dev.reader.TextReader;
import dev.util.OutputMaker;

public class Day03 extends Day{
	private int day = 3;
//	private String full;
	private String[] lines;
	@Override
	public void doPart1(boolean test) {
		int part = 1;
		long sum = 0L;
		try {
//			full = TextReader.readTextFile(test, day, part);
			lines = TextReader.getLinesFromTextFile(test, day, part);
		} catch (Exception e) {
			e.printStackTrace();
			return;
		}
		char[] lineChars;
		for(String line : lines) {
			char maxL = (char) 0;
			int indexMaxL = -1;
			lineChars = line.toCharArray();
			for(int i = 0; i < lineChars.length - 1 ;i++) {
				if( lineChars[i] > maxL  ) {
					indexMaxL = i;
					maxL = lineChars[i];
					if(maxL == '9') {
						break;
					}
				}
			}

			char maxR = (char) 0;
			for(int j = lineChars.length- 1; j > indexMaxL ;j--) {

				if( lineChars[j] > maxR ) {
					maxR = lineChars[j];
					if(maxR == '9') {
						break;
					}
				}

			}
			String fusedNum = "" + maxL + maxR;
			sum += Integer.parseInt(fusedNum);
		}
		OutputMaker.outputResult(test, day, part, sum);
	}
	@Override
	public void doPart2(boolean test) {
		int part = 1;
		long sum = 0L;
		try {
			lines = TextReader.getLinesFromTextFile(test, day, part);
		} catch (Exception e) {
			e.printStackTrace();
			return;
		}
		int maxDigits = 12;
		char[] digits;
		int lastIndex;
		char[] lineChars;
		for(String line : lines) {
			digits = new char[maxDigits];
			lastIndex = 0;
			lineChars = line.toCharArray();
			for(int i = 0;i < maxDigits;i++) {
				char max = 0;
				for(int c = lastIndex;c< lineChars.length - maxDigits + i + 1; c++) {
					if( lineChars[c] > max ) {
						max = lineChars[c];
						lastIndex = c;
						if(max == '9') {
							break;
						}
					}
				}
				digits[i] = max;
				lastIndex++;
			}
			String huge = "";
			for(char d : digits) {
				huge = huge + d;
			}
			sum+= Long.parseLong(huge);
		}
		
		OutputMaker.outputResult(test, day, part, sum);
	}
}
