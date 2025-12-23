package h1;

public class Grid {

    private Cell[][] gridArray;
    
    public Grid(Cell[] cells, int gridRows, int gridCols) {
        if(cells==null || gridRows<=0 || gridCols<=0)
            return;

        gridArray = new Cell[gridRows][gridCols];
        for(int row=0; row<gridRows; row++)
            for(int col=0; col<gridCols; col++)
                gridArray[row][col] = new Cell(row, col);
        
        for(Cell cell : cells)
            if(cell.getIndexRow()>0 && cell.getIndexRow()-1<gridRows && cell.getIndexCol()>0 && cell.getIndexCol()-1<gridCols)
                gridArray[cell.getIndexRow()-1][cell.getIndexCol()-1].setAlive(true);;
        
        for(int row=0; row<gridArray.length; row++)
            for(int col=0; col<gridArray[0].length; col++)
                gridArray[row][col].countLivingNeighbors(gridArray);
    }

    public void computeNextGen() {
        for(int row=0; row<gridArray.length; row++)
            for(int col=0; col<gridArray[0].length; col++)
                gridArray[row][col].countLivingNeighbors(gridArray);
        for(int row=0; row<gridArray.length; row++)
            for(int col=0; col<gridArray[0].length; col++)
                gridArray[row][col].setAlive(gridArray[row][col].isAliveNextGen());
    }

    public void computeGeneration(int n) {
        if(n<=0)
            return;
        for(int generation=0; generation<n; generation++)
            computeNextGen();
    }

    public Cell[][] getGridArray() {
        return gridArray;
    }

    public void setGridArray(Cell[][] gridArray) {
        this.gridArray = gridArray;
    }
}
