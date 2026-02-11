import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.*;

public class ClientUDP {
    private static DatagramSocket ds;

    public static void desplayGrid(String grid, int rows, int columns) {
        String[] lignes = grid.split("\n");
        for (int j = 0; j < columns; j++) {
            System.out.print("|" + (j));
            System.out.print("___");
        }
        System.out.println("|");
        for(int i = 0; i < rows; i++){
            for(int j = 0; j < columns; j++){
                System.out.print("|" + lignes[i].charAt(j));
                System.out.print("___");
            }
            System.out.println("|" + i);
        }
    }

    public static void desplayMessage(int rows, int columns) {
        try{
            int row = 0, col = 0;
            BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
            String  responce, res, grid, input;

            System.out.println("voullez vous afficher la grille? (oui/non)");
            input = reader.readLine();
            if(input.equals("oui")){
                responce = sendDatagramPacket(-2, -2);
                grid = responce;
                desplayGrid(grid, rows, columns);
            }

            while(true) {
                System.out.print("Choisissez une ligne (0 à " + (rows - 1) + ") : ");
                try {
                    row = Integer.parseInt(reader.readLine());
                    if (row >= 0 && row < rows) 
                        break;
                    System.out.println("Numéro de ligne invalide.");
                } catch (NumberFormatException e) {
                System.out.println("Veuillez entrer un nombre valide.");
                }
            }
            while(true) {
                System.out.print("Choisissez une colonne (0 à " + (columns - 1) + ") : ");
                try {
                    col = Integer.parseInt(reader.readLine());
                    if (col >= 0 && col < columns) break;
                    System.out.println("Numéro de colonne invalide.");
                } catch (NumberFormatException e) {
                    System.out.println("Veuillez entrer un nombre valide.");
                }
            }
            responce = sendDatagramPacket(row, col);
            res = responce.split(";")[0];
            grid = responce.split(";")[1];
            desplayGrid(grid, rows, columns);
            //res = receiveDatagramPacket();
            if(res.equals("true") || res.contains("tour invalide") || res.equals("position invalide")){
                System.out.println(res);
                desplayMessage(rows, columns);
            }else{
                System.out.println(res);
                System.exit(0);
            }

        } catch(Exception e) {
            System.out.println("Erreur lors de la saisie : " + e.getMessage());
        }      
    }

    public static String sendDatagramPacket(int row, int column) {
        try{
            String input = row + " " + column;
            byte[] buffer = input.getBytes();
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length, InetAddress.getByName("localhost"), 8000);
            ds.send(packet);
            return receiveDatagramPacket(ds);
        }catch(Exception e) {
            System.out.println("Erreur lors de l'envoi du paquet : " + e.getMessage());
            return null;
        }
    }

    public static String receiveDatagramPacket(DatagramSocket ds2) {
        try{
            DatagramPacket responsePacket = new DatagramPacket(new byte[512], 512);
            ds2.receive(responsePacket);
            String response = new String(responsePacket.getData(), 0, responsePacket.getLength());
            return response;
        }catch(Exception e){
            System.out.println("Erreur lors de reception du paquet : " +e.getMessage());
            return null;
        }
    }
    public static void main(String[] args) {
        int ligne = 0;
        int column = 0;
        try {
            System.out.println("est ce que tu as deja une grille? (oui/non)");
            BufferedReader init = new BufferedReader(new InputStreamReader(System.in));
            String gridInit = init.readLine();
            if(gridInit.equals("non")){
                System.out.println("choisiss le nombre de lignes de ta grille");
                BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
                ligne = Integer.parseInt(reader.readLine());
                System.out.println("choisiss le nombre de colonnes de ta grille");
                column = Integer.parseInt(reader.readLine());
                ds = new DatagramSocket();
                String response = sendDatagramPacket(ligne, column);
                System.out.println(response.split(";")[0]);
                //desplayGrid(response.split(";")[1], ligne, column);
            }
            else {
                ds = new DatagramSocket();
                String response = sendDatagramPacket(-1, -1);
                System.out.println(response.split(";")[0]);
                ligne = Integer.parseInt(response.split(";")[2]);
                System.out.println("nombre de lignes de la grille: " + ligne);
                column = Integer.parseInt(response.split(";")[3]);
                System.out.println("nombre de colonnes de la grille: " + column);
                //desplayGrid(response.split(";")[1], ligne, column); 
            }
            //initializeAffichage(ligne, column);          
            //while (true) {
                desplayMessage(ligne, column);
            //}
        }
        catch (Exception e) {
            System.out.println("Erreur lors de creaton de grid");
        }
    }  
}
