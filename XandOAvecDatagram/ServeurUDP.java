import java.net.*;

public class ServeurUDP {
   public static void main(String[] args) throws Exception {
        boolean first = true;
        String data, player1 = null, player2 = null, currentPlayer = player1;
        DatagramPacket msg;
        boolean turnPlayer1 = true;
        Grid  grid = null;
        int row, column;
        DatagramSocket ds = new DatagramSocket(8000);
        System.out.println("serveur UDP demarre");
        byte[] buffer = new byte[512];
        while(true) {
            msg = new DatagramPacket(buffer, buffer.length);
            ds.receive(msg);
            data = new String(msg.getData(), 0, msg.getLength());
            System.out.println("Reçu du client: " + data + msg.getAddress().toString() + ":" + msg.getPort());
            row = Integer.parseInt(data.split(" ")[0]);
            column = Integer.parseInt(data.split(" ")[1]);
            if(first){     
                player1 = "player1 ;" + msg.getAddress().toString() + ":" + msg.getPort();
                System.out.println("Premier joueur connecté: " + player1);

                grid = new Grid(row, column);
                System.out.println("Création de la grille de jeu de taille " + row + "x" + column);

                sendResponse(ds, msg, "Grille créée avec " + row + " lignes et " + column + " colonnes ;" + grid.gridToString());
                first = false;
            } else {
                if (row == -1 && column == -1 && player2 == null) {
                    player2 = "player2 ;" + msg.getAddress().toString() + ":" + msg.getPort();
                    System.out.println("Deuxième joueur connecté: " + player2);
                    sendResponse(ds, msg, "Bienvenue dans le jeu ;" + grid.gridToString() + ";" + grid.getRows() + ";" + grid.getColumns());
                } else {
                    if(row == -2 && column == -2){
                        sendResponse(ds, msg, grid.gridToString());
                        continue;
                    }
                    currentPlayer = msg.getAddress().toString() + ":" + msg.getPort();
                    System.out.println("le joueur actuel: " + currentPlayer);
                    if ((turnPlayer1 && !currentPlayer.equals(player1.split(";")[1])) || (!turnPlayer1 && !currentPlayer.equals(player2.split(";")[1]))) {
                        System.out.println("C'est pas ton tour joueur: " + currentPlayer);
                        System.out.println(player1.split(";")[1] + " " + player2.split(";")[1]);
                        sendResponse(ds, msg, "tour invalide, c' est le tour de l'autre joueur" + grid.gridToString());
                    }else {
                        if(row < 0 || row >= grid.getRows() || column < 0 || column >= grid.getColumns()) {
                            System.out.println("Position invalide reçue: " + row + ", " + column);
                            sendResponse(ds, msg, "position invalide;" + grid.gridToString());
                        } else {
                            if(grid.checkPosition(row, column)) {
                                if(grid.modifyGrid(row, column, turnPlayer1 ? 'X' : 'O')){
                                    System.out.println("Grille modifiée à la position: " + row + ", " + column + " par " + currentPlayer);
                                    if(grid.checkWin(row, column, turnPlayer1 ? 'X' : 'O')){
                                        sendResponse(ds, msg, "felicitations " + currentPlayer + " as gagne;" + grid.gridToString());
                                        System.exit(0);
                                    }else{
                                        sendResponse(ds, msg, "true;" + grid.gridToString());
                                        turnPlayer1 = !turnPlayer1;
                                    }
                                } else {
                                    sendResponse(ds, msg, "Il ne reste plus de place dans la grille, match nul;" + grid.gridToString());
                                    System.exit(0);
                                }
                            } else {
                                System.out.println("Position déjà occupée reçue: " + row + ", " + column);
                                sendResponse(ds, msg, "position invalide;" + grid.gridToString());
                                //responseData = "position invalide";
                                //response = new DatagramPacket(responseData.getBytes(), responseData.length(), msg.getAddress(), msg.getPort());;
                                //ds.send(response);
                            }    
                        }    
                    } 
                }    
            }

        }
    }

    private static void sendResponse(DatagramSocket ds, DatagramPacket msg, String responseData) throws Exception {
        DatagramPacket response1 = new DatagramPacket(responseData.getBytes(), responseData.length(), msg.getAddress(), msg.getPort());
        ds.send(response1);
    }
    
    /* 

    private static void sendTo2Players(DatagramSocket ds, String responseData, String player1, String player2) throws Exception {
        String addr1 = player1.split(";")[1].split(":")[0].replace("/", "");
        int port1 = Integer.parseInt(player1.split(";")[1].split(":")[1]);
        String addr2 = player2.split(";")[1].split(":")[0].replace("/", "");
        int port2 = Integer.parseInt(player2.split(";")[1].split(":")[1]);

        DatagramPacket packet1 = new DatagramPacket(responseData.getBytes(), responseData.length(), InetAddress.getByName(addr1), port1);
        DatagramPacket packet2 = new DatagramPacket(responseData.getBytes(), responseData.length(), InetAddress.getByName(addr2), port2);

        ds.send(packet1);
        ds.send(packet2);
    }

    */
}