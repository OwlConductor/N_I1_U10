package h2;

public class Spielstein {

    private int currentRow;
    private int currentCol;
    private Spielbrett brett;

    public Spielstein(Spielbrett brett, int indexRow, int indexCol) {
        if(brett==null || indexRow<0 || indexCol<0)
            return;
        this.brett = brett;
        this.currentRow = indexRow;
        this.currentCol = indexCol;
    }

    private boolean movesOut() {
        if(currentRow>=0 && currentRow<brett.getBrett().length && currentCol>=0 && currentCol<brett.getBrett()[0].length) {
            switch (brett.getBrett()[currentRow][currentCol].getDirection()) {
                case 'U':
                case 'D':
                case 'L':
                case 'R':
                    return true;
                default:
                    break;
            }
        }
        return false;
    }

    public void go(int n) {
        if(n<0 || n==0 || brett==null)
            return;
        if(!(currentRow>=0 && currentRow<brett.getDim() && currentCol>=0 && currentCol<brett.getDim()))
            return;
        
        for(int move=0; move<n; move++) {
            if(brett.getBrett()[currentRow][currentCol].isBoese())
                return;
            switch (brett.getBrett()[currentRow][currentCol].getDirection()) {
                case 'U':
                    if(currentRow>0)
                        currentRow--;
                    break;
                case 'D':
                    if (currentRow<brett.getDim()-1)
                        currentRow++;
                    break;
                case 'L':
                    if (currentCol>0)
                        currentCol--;
                    break;
                case 'R':
                    if (currentCol<brett.getDim()-1)
                        currentCol++;
                    break;
                default:
                    break;
            }
        }
    }

    public int getCurrentRow() {
        return currentRow;
    }

    public void setCurrentRow(int currentRow) {
        this.currentRow = currentRow;
    }

    public int getCurrentCol() {
        return currentCol;
    }

    public void setCurrentCol(int currentCol) {
        this.currentCol = currentCol;
    }

    public Spielbrett getBrett() {
        return brett;
    }

    public void setBrett(Spielbrett brett) {
        this.brett = brett;
    }
}
