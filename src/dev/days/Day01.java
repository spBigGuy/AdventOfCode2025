package dev.days;

import dev.reader.TextReader;
import dev.util.OutputMaker;

public class Day01 extends Day{
	private int day = 1;
	String[] lines;
	private int[] instructions;

	@Override
	public void doPart1(boolean test) {
		int part = 1;
		try {
			lines = TextReader.getLinesFromTextFile(test, day, part);
		} catch (Exception e) {
			e.printStackTrace();
			return;
		}
		int spot = 50;
		int sum = 0;
		initInstructions();
		for(int instruction : instructions) {
			spot += instruction;
			if(spot > 99) {
				spot = spot%100;
			}
			else if( spot <0  ) {
				while(spot <0 ) {
					spot += 100;
				}
			}
			if(spot == 0) {
				sum++;
			}
		}
		OutputMaker.outputResult(test, day, part, sum);
	}

	@Override
	public void doPart2(boolean test) {
		int part = 1;
		int sum = 0;
		int spot = 50;
		try {
			lines = TextReader.getLinesFromTextFile(test, day, part);
		} catch (Exception e) {
			e.printStackTrace();
			return;
		}
		initInstructions();
		
		for(int instruction : instructions) {
			spot += instruction;
			boolean counted = false;
			if(spot >99) {
				sum += spot/100;
				spot = spot%100;
				counted = true;
			}
			else if(spot < 0) {
				if(spot - instruction == 0) {
					sum--;
				}
				while(spot < 0) {
					spot += 100;
					sum++;
				}
			}
			if(!counted && spot == 0) {
				sum++;
			}
		}
		OutputMaker.outputResult(test, day, part, sum);
	}


	private void initInstructions() {
		instructions = new int[lines.length];
		int mult;
		int i = 0;
		for(String line: lines) {
			if(line.charAt(0) == 'R') {
				mult = 1;
			}
			else {
				mult = -1;
			}
			instructions[i] = mult * Integer.parseInt( line.substring(1) );
			i++;
		}
	}
}
