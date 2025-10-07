
public class Snake {
	//@author Amna Sajjad
	//This class focuses on the movements of the snake
	//mainly we are changing the lengths of the snake as it moves
	//we are changing the snake's direction	
int row;
int col;
private int snakeLength; //this is the number of gridSqaures occupied by snake
private GridPosition[]snakeBody; //stores number of grid squares occupied of snakes body

//create constructor for Snake Class
	
public Snake(int row, int col) {
	snakeLength=1;
	snakeBody=new GridPosition[5]; 
	snakeBody[0]= new GridPosition(row,col); //snake head position

}

public int getLength() {
	
	return snakeLength;
}

public GridPosition[] getSnakeBody() {
	
	return snakeBody;
}

public GridPosition getGridPosition(int index)	{
	if(index<0 || index>=snakeLength) { //by doing this we are checking if index is out of bounds
		
		return null; 
	}
	
	return snakeBody[index]; //otherwise compiler functions normally and returns array
	
	
}

//shrinking size of snake by 1
public void shrink() {
	if(snakeLength>0) {
 snakeLength=snakeLength-1;
	}
}

//checking if pos is in array snakeBody
public boolean snakeGridPosition(GridPosition pos) {
	//we need to use for loop so that we can go through array values
	for(int i= 0; i<snakeLength; i++) {
		
		if(snakeBody[i].equals(pos)) {
			
			return true;
		}
	}
	
	return false;
}

//this returns the new head position- depends on new direction
public GridPosition newHeadGridPosition(String direction) {
	GridPosition head= snakeBody[0]; //current head position
	
	//define new head parameters
	int updatedRow=head.getRow();
	
	int updatedCol= head.getCol();
	//using conditional statements for the positions
	
	
	if(direction.equals("up")){
		//snake moves in "up" direction
		updatedRow--;
	}
	
	else if(direction.equals("down")) {
		updatedRow++;
		//snake moved in "down" direction
	}
	
	else if(direction.equals("right")) {
		updatedCol++;
		//snake moves in "right" direction
	}
	
	else if(direction.equals("left")) {
		updatedCol--;
		//snake moves in "left" direction
	}
			

	
	
	return new GridPosition(updatedRow, updatedCol);
}

//move snake in specific direction
public void moveSnake(String direction) {
	//here we are looping and shifting all body parts to the right
	for(int i=snakeLength-1; i>=0; i--) {
		snakeBody[i]=snakeBody[i-1]; //here we are moving the snakes body parts to the previous grid position
	}
	snakeBody[0]=newHeadGridPosition(direction); //new head position
}

public void invertSnake(int gridCols) {
	//here you are looping through the array and checking if the grid position=g
	//if it is g then we are using .set to change it, this allows us to mirror the column position
	for(int i=0; i< snakeLength; i++) {
		
		GridPosition g= snakeBody[i]; //here you want to get the gridPosition object
			g.setCol(gridCols-1-g.getCol()); //now mirror the column position
			
		
	}	
}

public void growSnake(String direction) { //this method increases the length of the snake by 1
	//first check if array is the same size
	if(snakeLength==snakeBody.length) {
		increaseArraySize(); //if its the same then increase size
	}
	
	for(int i=snakeLength-1; i>=0; i--) {
		//shifting all elements to the right
		snakeBody[i+1]=snakeBody[i];
	}
	
	//now set the new head position again 
	snakeBody[0]=newHeadGridPosition(direction);
	
	//increase snakes length 
	snakeLength= snakeLength+1;

	
}

private void increaseArraySize() { //this method checks certain size conditions of the snake and updates it if needed 
	
	int updatedSize;
	
	if(snakeLength<10) {
		//here we are doubling the array if its less than 10
		updatedSize= snakeBody.length*2;
	}
	else {
		//otherwise we are increasing by 8
		updatedSize= snakeBody.length +8;
	}
	//new updated array
	GridPosition[] updatedBody= new GridPosition[updatedSize];
	
	//copy elements from old array to new one
	
	for(int i=0; i<snakeLength; i++) {
		updatedBody[i]=snakeBody[i];
	}
	
	snakeBody= updatedBody; //update snakBody
}

}
