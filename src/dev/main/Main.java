package dev.main;

import dev.days.*;

public class Main {
	public static void main(String[] args) {
		//int day = Integer.parseInt(args[0]);
		int day = 5;
		Day d = null;		
		switch(day) {
		case 1:
			d = new Day01();
			break;
		case 2:
			d = new Day02();
			break;
		case 3:
			d = new Day03();
			break;
		case 4:
			d = new Day04();
			break;
		case 5:
			d = new Day05();
			break;
		case 6:
			break;
		case 7:
			break;
		case 8:
			break;
		case 9:
			break;
		case 10:
			break;
		case 11:
			break;
		case 12:
			break;
		default:
			System.out.println("Day not included");
		}
		d.doPart1(true);
		d.doPart1(false);
		d.doPart2(true);
		d.doPart2(false);
		System.exit(0);
	}
}
