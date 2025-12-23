package h1;

public class Cell {
    
    private int indexRow;
    private int indexCol;
    private boolean alive;
    private int numLivingNeighbors;
    private boolean isAliveNextGen;

    public Cell(int indexRow, int indexCol, boolean alive){
        if (indexRow<0 || indexCol<0)
            return;

        this.indexRow = indexRow;
        this.indexCol = indexCol;
        this.alive = alive;
    }

    public Cell(int indexRow, int indexCol) {
        if (indexRow<0 || indexCol<0)
            return;

        this.indexRow = indexRow;
        this.indexCol = indexCol;
    }

    public void countLivingNeighbors(Cell[][] gridArray) {
        if(gridArray==null)
            return;

        numLivingNeighbors=0;
        for(int row=indexRow-1; row<indexRow+2; row++)
            for(int col=indexCol-1; col<indexCol+2; col++)
                if(!((row==indexRow && col==indexCol)))
                    if(row>=0 && row<gridArray.length && col>=0 && col<gridArray[0].length)
                        if(gridArray[row][col].isAlive())
                            numLivingNeighbors++;
        
        decideNextStatus();
    }

    private void decideNextStatus() {
        if(alive) {
            if (numLivingNeighbors<2 || numLivingNeighbors>3)
                this.isAliveNextGen = false;
            else
                isAliveNextGen = true;
        } else {
            if (numLivingNeighbors==3)
                this.isAliveNextGen = true;
            else
                isAliveNextGen = false;
        }
    }

    public int getIndexRow() {
        return indexRow;
    }

    public void setIndexRow(int indexRow) {
        this.indexRow = indexRow;
    }

     public int getIndexCol() {
        return indexCol;
    }

    public void setIndexCol(int indexCol) {
        this.indexCol = indexCol;
    }

    public boolean isAlive() {
        return alive;
    }

    public void setAlive(boolean alive) {
        this.alive = alive;
    }
    public int getNumLivingNeighbors() {
        return numLivingNeighbors;
    }

    public void setNumLivingNeighbors(int numLivingNeighbors) {
        this.numLivingNeighbors = numLivingNeighbors;
    }

    public boolean isAliveNextGen() {
        return isAliveNextGen;
    }

    public void setAliveNextGen(boolean isAliveNextGen) {
        this.isAliveNextGen = isAliveNextGen;
    }
}
