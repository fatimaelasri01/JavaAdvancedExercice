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
                player1 = "player1" + msg.getAddress().toString() + ":" + msg.getPort();
                grid = new Grid(row, column);
                sendResponse(ds, msg, "Grille créée avec " + row + " lignes et " + column + " colonnes ;" + grid.gridToString());
                first = false;
            }else if(player2 == null){
                player2 = "player2" + msg.getAddress().toString() + ":" + msg.getPort();
            }
            else{
                currentPlayer = msg.getAddress().toString() + ":" + msg.getPort();
                if ((turnPlayer1 && !currentPlayer.equals(player1)) || (!turnPlayer1 && !currentPlayer.equals(player2))) {
                    sendResponse(ds, msg, "tour invalide, c' est le tour de l'autre joueur" + currentPlayer + ";" + grid.gridToString());
                }else {
                    if(grid.checkPosition(row, column)) {
                        if(grid.modifyGrid(row, column, turnPlayer1 ? 'X' : 'O')){
                            if(grid.checkWin(row, column, turnPlayer1 ? 'X' : 'O')){
                                sendResponse(ds, msg, "felicitations" + currentPlayer + " tu as gagne ;" + grid.gridToString());
                                System.exit(0);
                            }else{
                                sendResponse(ds, msg, "true ;" + grid.gridToString());
                                turnPlayer1 = !turnPlayer1;
                            }
                        } else {
                            sendResponse(ds, msg, "Il ne reste plus de place dans la grille, match nul ;" + grid.gridToString());
                            System.exit(0);
                        }
                    } else {
                        sendResponse(ds, msg, "position invalide ;" + grid.gridToString());
                        //responseData = "position invalide";
                        //response = new DatagramPacket(responseData.getBytes(), responseData.length(), msg.getAddress(), msg.getPort());;
                        //ds.send(response);
                    }
                }
            } 
        }
    }

    private static void sendResponse(DatagramSocket ds, DatagramPacket msg, String responseData) throws Exception {
        DatagramPacket response = new DatagramPacket(responseData.getBytes(), responseData.length(), msg.getAddress(), msg.getPort());
        ds.send(response);
    }
}