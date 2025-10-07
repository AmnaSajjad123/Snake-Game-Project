
public class GridPosition {
	//This class represents and focuses on the position of a grid square
	//@author Amna Sajjad
	//define two instance variables
	private int posRow;
	private int posCol;
	
	
	//Constructor for public class
	GridPosition(int row, int col){
		this.posRow= row;
		this.posCol= col;
		
	}
	
	//This is a Getter for posRow
	//getter is used to retrieve the value of posRow in this case
	public int getRow() {
		
		return posRow;
	}
	
	//This is a Getter for posCol
	public int getCol() {
		
		return posCol;
	}
	
	//This is a setter for posRow
	//this updates the value for posRow
	 public void setRow(int newRow) {
		
		this.posRow = newRow; //stores value of newRow in posRow
	}

	//This is a setter for posCol
	public void setCol(int newCol) {
		
		this.posCol = newCol; // this refers to the instance variable 
	}
	
	//Now we need to check if the position values are equal
	public boolean equals(GridPosition otherPosition) {
		
		if(this.posRow==otherPosition.getRow() && this.posCol==otherPosition.getCol()) {
			return true; //this conditional statement returns true if both positions have same values stored
		}
		else { //otherwise returns false
			
			return false;
		}
		
	
	}
	
	
}
