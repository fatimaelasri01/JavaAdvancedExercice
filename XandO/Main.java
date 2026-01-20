import java.io.BufferedReader;
import java.io.InputStreamReader;
public class Main {
    public static void main(String[] args) {
        int ligne = 0;
        int column = 0;
        Grid grid = null;
        try {
            System.out.println("choisiss le nombre de lignes de ta grille");
            BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
            ligne = Integer.parseInt(reader.readLine());
            System.out.println("choisiss le nombre de colonnes de ta grille");
            column = Integer.parseInt(reader.readLine());
            grid = new Grid(ligne, column);
            grid.desplayGrid();
        }
        catch (Exception e) {
            System.out.println("Erreur lors de la création de la grille : " + e.getMessage());
            return;
        }

        final Grid finalGrid =
        grid;
        Thread player1 = new Thread(new Runnable() {
            @Override
            public void run() {
                Player p1 = new Player("player1", 'X');
                try {   
                    p1.player1(finalGrid);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.out.println("Thread player1 interrompu.");
                }
            }
        });

        Thread player2 = new Thread(new Runnable() {
            @Override
            public void run() {
                Player p2 = new Player("player2", 'O');
                try {
                    p2.player2(finalGrid);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.out.println("Thread player2 interrompu.");
                }
            }
        });

        player1.start();
        player2.start();
    }
}