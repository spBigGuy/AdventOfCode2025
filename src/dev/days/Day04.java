package dev.days;


import dev.reader.TextReader;
import dev.util.GridUtils;
import dev.util.OutputMaker;

public class Day04 extends Day{

	//	private String full;
	private char[][] grid;
	private int day = 4;
	private String[] lines;
	@Override
	public void doPart1(boolean test) {
		int part = 1;
		long sum = 0;
		try {
			lines = TextReader.getLinesFromTextFile(test, day, part);
		} catch (Exception e) {
			e.printStackTrace();
			return;
		}
		grid = GridUtils.getCharGridFromLines(lines);
		int occupied;
		boolean[][] counted = new boolean[grid.length][grid[0].length];
		for(int i = 0; i < grid.length ; i++) {
			for(int j = 0;j < grid[i].length ; j++) {
				if(grid[i][j] == '@') {
					occupied = 0;
					for(int[] d : GridUtils.DIRECTIONS_VEC) {
						int nextX = i + d[0];
						int nextY = j + d[1];
						if( GridUtils.checkOutOfBounds(grid,nextX,nextY) ) {
							continue;
						}
						else if(grid[nextX][nextY] == '@'){
							occupied++;
						}
						if(occupied >=4){
							break;
						}
					}
					if(occupied<4){
						sum++;
						counted[i][j]= true;
					}
				}
			}
		}
		OutputMaker.outputResult(test, day, part, sum);
	}

	@Override
	public void doPart2(boolean test) {
		try {
			lines = TextReader.getLinesFromTextFile(test, day, 1);
		} catch (Exception e) {
			e.printStackTrace();
			return;
		}
	grid = GridUtils.getCharGridFromLines(lines);
	char[][] cGrid = grid.clone();
//	int part = 2;
	long sum = 0;
	int occupied;
    boolean[][] counted;
    
    while(true) {
    	counted = new boolean[cGrid.length][cGrid[0].length];
    	for(int i= 0;i<cGrid.length;i++){
            for(int j = 0;j<cGrid[i].length;j++){
                
                if(cGrid[i][j] == '@'){
                    occupied = 0;
                    for(int[] d: GridUtils.DIRECTIONS_VEC){
                        int nextX = i+d[0];
                        int nextY = j+d[1];
                        if(GridUtils.checkOutOfBounds(cGrid, nextX,nextY)){
                            continue;
                        }
                        else if(cGrid[nextX][nextY] == '@'){
                            occupied++;
                        }
                        if(occupied >=4){
                            break;
                        }
                        
                    }
                    
                    if(occupied<4){
                        sum++;
                        counted[i][j]= true;
                    }
                    
                }
            }
        }
    	
    	//System.out.println("Loop:" + loop++);
    	//printCountedGrid(grid,counted);
    	//System.out.println();
    	if(nothingCounted(counted)) {
    		break;
    	}
    	
    	for(int i = 0;i< counted.length;i++) {
    		for(int j = 0;j < counted[i].length; j++) {
    			if(counted[i][j]) {
    				cGrid[i][j] = '.';
    			}
    		}
    	}
    	
    }
	
	OutputMaker.outputResult(test, day, 2, sum);

	}
	
	private boolean nothingCounted(boolean[][] counted ) {
    	for(boolean[] row : counted) {
    		for(boolean c : row) {
    			if(c)
    				return false;
    		}
    	}
    	return true;
    }
}
