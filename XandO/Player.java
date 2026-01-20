import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Player  {
    private String name;
    private char symbol;
    private static boolean turnPlayer1 = true;

    public Player(String name, char symbol) {
        this.name = name;
        this.symbol = symbol;
    }

    public String getName() {
        return name;
    }

    public char getSymbol() {
        return symbol;
    }


    public boolean checkPosition(int row, int column, Grid grid) {
            return grid.getGrid()[row][column] == ' ';
        }

    private void desplayMessage(Grid grid) {
        try {
            int row = 0, column = 0;
            BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
            System.out.println("C'est au tour de " + this.name + " de jouer.");
            System.out.println("Ton symbole est : " + this.symbol);
            while (true) {
                System.out.print("Choisissez une ligne (0 à " + (grid.getRows() - 1) + ") : ");
                try {
                    row = Integer.parseInt(reader.readLine());
                    if (row >= 0 && row < grid.getRows()) break;
                    System.out.println("Numéro de ligne invalide.");
                } catch (NumberFormatException e) {
                System.out.println("Veuillez entrer un nombre valide.");
                }
            }
            while (true) {
                System.out.print("Choisissez une colonne (0 à " + (grid.getColumns() - 1) + ") : ");
                try {
                    column = Integer.parseInt(reader.readLine());
                    if (column >= 0 && column < grid.getColumns()) break;
                    System.out.println("Numéro de colonne invalide.");
                } catch (NumberFormatException e) {
                    System.out.println("Veuillez entrer un nombre valide.");
                }
            }
            if (checkPosition(row, column, grid)) {
                if (grid.modifyGrid(row, column, this.symbol)) {
                    grid.desplayGrid();
                    if (grid.checkWin(row, column, this.symbol)) {
                        System.out.println("Félicitations " + this.name + ", tu as gagné !");
                        System.exit(0);
                    }
                } else {
                    grid.desplayGrid();
                    System.out.println("Oops! Il ne reste plus de place dans la grille, match nul !");
                    System.exit(0);
                }
            }
            else {
                System.out.println("Position déjà prise, choisissez une autre position.");
                desplayMessage(grid);
            }
        } catch (Exception e) {
            System.out.println("Erreur lors de la saisie : " + e.getMessage());
        }      
    }

    public void changeTurn() {
        synchronized(Player.class) {
            turnPlayer1 = !turnPlayer1;
            Player.class.notifyAll();
        }
    }

    public void player1(Grid grid) throws InterruptedException {
        while (true) {
            synchronized(Player.class) {    
                if (!turnPlayer1)
                    Player.class.wait();
                desplayMessage(grid);
                changeTurn();
            }
        }
    }

    public void player2(Grid grid) throws InterruptedException {
        while (true) {
            synchronized(Player.class) {
                if (turnPlayer1)
                    Player.class.wait();
                desplayMessage(grid);
                changeTurn();
            }
        }
    }
}