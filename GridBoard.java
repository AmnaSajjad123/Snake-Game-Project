
public class GridBoard {
	//@author Amna Sajjad
	//This class represents the board game where the snake
	//moves around and eats apples
	
	//4 private instance variables will be written for this class
	
	//these represents the # of columns & rows on grid
	private int board_cols;
	
	private int board_rows;
	
	//this is an object of Snake Class--> Is the Snake
	private Snake theSnake;
	
	private String [][] gridMatrix; //2D array for the grid
	//this matrix stores the content of each square on the grid
	
	//Constructor for class for GridBoard
	public GridBoard(String gridFile){
		//Need to implement reading gridFile here
		
		//this process reads the file 
		MyFileReader reader = new MyFileReader(gridFile);
		
		//read first two numbers: these first two numbers are not used
		// both ignored
		reader.readInt(); //width of each grid square
		reader.readInt(); //length 
		
		
		//Now read the number of columns and rows
		board_cols= reader.readInt();
		board_rows= reader.readInt();
		
		int snakeRow = reader.readInt();
        int snakeCol = reader.readInt();
        
        theSnake = new Snake(snakeRow, snakeCol);
        
        gridMatrix= new String[board_rows][board_cols];

        for(int r=0; r<board_rows; r++ ) {
        	
        	for(int c=0; c<board_cols; c++) {
        		
        		//initialize all values to be empty
        		gridMatrix[r][c]="empty";
        		
        	}
        }
		//now we need to read the rest of the file 
        //rest of file is read so that we can place 
        //rocks or apples, etc at specified coordinates
        //this while statement makes the compiler to keep reading the file until end of file
        while(!reader.endOfFile()) {
        	
        	int row= reader.readInt();
        	int col= reader.readInt();
        	String content= reader.readString();
        	
        	//now we need to place the content in the grid
        	gridMatrix[row][col]= content;
        	
        }
        
      
        
        
	}
	
	//other public methods:
    
	public String getObject(int row, int col) {
		
		return gridMatrix[row][col];
	}
	
	public void setObject(int row, int col, String newObject) {
		
		gridMatrix[row][col]= newObject;
	}
	
	public Snake getSnake() {
		return theSnake;
	}
	
	public void setSnake(Snake newSnake) {
		
		theSnake= newSnake;
	}
	
	public int getNumCols() {
		
		return board_cols;
	}
	
	public int getNumRows() {
		return board_rows;
	}
	
	public String getType(int row, int col) {
		return gridMatrix[row][col];
	}
	
	public void invertGrid() { 
//the first line goes through each row of the grid, variable r represents current row index
		for(int r=0; r<board_rows; r++) {
//this loop iterates through the columns of current row (only half)
			for(int c=0; c<board_cols/2; c++) {
				//we need to temporarily store the current value
				String current= gridMatrix[r][c];
				//now swap that value with an opposite column
				
				gridMatrix[r][c]=gridMatrix[r][board_cols-1-c];
				
				//now make the new changed value of gridMatrix equal to current
				gridMatrix[r][board_cols-1-c]=current;
			}
			
		}
		
		//call the invertSnake method here
		
		theSnake.invertSnake(board_cols);
	}

}
