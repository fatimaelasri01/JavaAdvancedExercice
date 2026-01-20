public class Grid {
    private char[][] grid;
    private int rows;
    private int columns;
    private int winnerNumber;
    private static int cpt = 0;

    public Grid(int rows, int columns) {
        this.rows = rows;
        this.columns = columns;
        this.grid = new char[rows][columns];
        if (rows >= columns && rows <= 5) {
            this.winnerNumber = columns;
        } else if (columns > rows && columns <= 5) {
            this.winnerNumber = rows;
        } else {
            this.winnerNumber = 5;
        }
        initializeGrid();
    }

    private void initializeGrid() {
        for (int i = 0; i < this.rows; i++) {
            for (int j = 0; j < this.columns; j++) {
                this.grid[i][j] = ' ';
            }
        }
    }

    public int getRows() {
        return this.rows;
    }

    public int getColumns() {
        return this.columns;
    }

    public char[][] getGrid() {
        return this.grid;
    }
    /*
    public void desplayGrid() {
        for (int j = 0; j < this.columns; j++) {
            System.out.print("|" + (j));
            System.out.print("___");
        }
        System.out.println("|");
        for (int i = 0; i < this.rows; i++) {
            for (int j = 0; j < this.columns; j++) {
                System.out.print("|" + this.grid[i][j]);
                System.out.print("___");
            }
            System.out.println("|" + i);
        }
    }
    */

    public String gridToString(){
        String result = "";
        for (int i = 0; i < this.rows; i++) {
            for (int j = 0; j < this.columns; j++) {
               result += this.grid[i][j] + " ";
            }
            result += "\n";
        }
        return result;
    }

    public boolean checkPosition(int row, int column) {
        return this.grid[row][column] == ' ';
    }

    public boolean modifyGrid(int row, int column, char symbol) {
        if (cpt < (this.rows * this.columns)) {
            this.grid[row][column] = symbol;
            cpt++;
            if (cpt == this.rows * this.columns)
                return false;
            System.out.println("Nombre de coups joués : " + cpt);
            return true;
        }
        return false;
    }

    public boolean checkWin(int row, int column, char symbol) {
        return checkRow(row, column, symbol) || checkColumn(row, column, symbol) || checkDiagonals(row, column, symbol);
    }

    private boolean checkRow(int row, int column, char symbol) {
        int count;
        if (column == 0)
            count = checkRowRight(row, column, symbol); // -->
        else if (column == this.columns - 1)
            count = checkRowLeft(row, column, symbol); // <--
        else
            count = checkRowRight(row, column, symbol) + checkRowLeft(row, column, symbol) - 1; // <-->
        return count == this.winnerNumber;
        
    }

    private int checkRowRight(int row, int column, char symbol) { // -->
        int count = 0;
        while (column < this.columns && this.grid[row][column] == symbol) {
            count++;
            column++;
        }
        return count;
    }

    private int checkRowLeft(int row, int column, char symbol) { // <--
        int count = 0;
        while (column >= 0 && this.grid[row][column] == symbol) {
            count++;
            column--;
        }
        return count;
    }

    private boolean checkColumn(int row, int column, char symbol) {
        int count;
        if (row == 0)
            count = checkColumnDown(row, column, symbol); 
        else if (row == this.rows - 1)
            count = checkColumnUp(row, column, symbol); 
        else
            count = checkColumnDown(row, column, symbol) + checkColumnUp(row, column, symbol) - 1;
        return count == this.winnerNumber;
    }

    private int checkColumnDown(int row, int column, char symbol) {
        int count = 0;
        while (row < this.rows && this.grid[row][column] == symbol) {
            count++;
            row++;
        }
        return count;
    }

    private int checkColumnUp(int row, int column, char symbol) {
        int count = 0;
        while (row >= 0 && this.grid[row][column] == symbol) {
            count++;
            row--;
        }
        return count;
    }

    private boolean checkDiagonals(int row, int column, char symbol) {
        int count = checkDiagonalsTop(row, column, symbol) + checkDiagonalsBottom(row, column, symbol) - 1;
        return count == this.winnerNumber;
    }

    private int checkDiagonalsTop(int row, int column, char symbol) {
        int count = 0;
        while (row >= 0 && column >= 0 && this.grid[row][column] == symbol) {
            count++;
            row--;
            column--;
        }
        return count;
    }

    private int checkDiagonalsBottom(int row, int column, char symbol) {
        int count = 0;
        while (row < this.rows && column < this.columns && this.grid[row][column] == symbol) {
            count++;
            row++;
            column++;
        }
        return count;
    }
}