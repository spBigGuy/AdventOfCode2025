package dev.days;

import java.io.IOException;

import dev.days.day05.RangeList;
import dev.reader.TextReader;
import dev.util.OutputMaker;

public class Day05 extends Day{

	private int day = 5;

	@Override
	public void doPart1(boolean test) {
		int part = 1;
		long sum = 0L;
		String full = null;
		try {
			full = TextReader.readTextFile(test, day, part);
		} catch (IOException e) {
			e.printStackTrace();
			return;
		}

		String[] ranges = full.split("\n\n")[0].split("\n");
		String[] ingredients = full.split("\n\n")[1].split("\n");
		long ingred, max, min;
		for(String i : ingredients) {
			ingred = Long.parseLong(i);
			for(String range: ranges) {
				max = Long.parseLong(range.split("-")[1]);
				min = Long.parseLong(range.split("-")[0]);
				if(ingred < min) {
					continue;
				} 
				else if(ingred >max) {
					continue;
				}
				else {
					sum++;
					break;
				}
			}
		}
		OutputMaker.outputResult(test, day, part, sum);
	}

	@Override
	public void doPart2(boolean test) {
		long sum = 0L;
		String full = null;
		try {
			full = TextReader.readTextFile(test, day, 1);
		} catch (IOException e) {
			e.printStackTrace();
			return;
		}
		String[] ranges = full.split("\n\n")[0].split("\n");
		
		RangeList rangeList = new RangeList();
		rangeList.addAll(ranges);
		rangeList.purgeMultiples();
		rangeList.cleanOverlaps();
		sum = rangeList.getFullFreshCount();
		OutputMaker.outputResult(test, day, 2, sum);

	}

}
