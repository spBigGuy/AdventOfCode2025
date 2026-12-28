package dev.main;

import dev.days.*;

public class Main {
	public static void main(String[] args) {
		//int day = Integer.parseInt(args[0]);
		int day = 2;
		Day d = null;		
		switch(day) {
		case 1:
			d = new Day01();
			break;
		case 2:
			d = new Day02();
			break;
		case 3:
//			Day03 d3 = new Day03();
//			d3.d3p1(true);
//			d3.d3p1(false);
//			d3.d3p2(true);
//			d3.d3p2(false);
			break;
		case 4:
//			Day04 d4 = new Day04();
//			d4.d4p1(true);
//			d4.d4p1(false);
//			d4.d4p2(true);
//			d4.d4p2(false);
			break;
		case 5:
//			Day05 d5 = new Day05();
//			d5.d5p1(true);
//			d5.d5p1(false);
//			d5.d5p2(true);
//			d5.d5p2(false);
//			break;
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
